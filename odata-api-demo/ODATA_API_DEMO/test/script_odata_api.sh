export CLIENT_ID='CLIENT_ID_HERE'
export CLIENT_SECRET='CLIENT_SECRET_HERE'
export TOKEN_ENDPOINT=https://SAP_TOKEN_URL_HERE/oauth/token
export API_ENDPOINT='https://SAP_API_URL_HERE/gw/odata/SAP/ODATA_API_DEMO;v=1/ProductSet'
 
# Get Bearer token
response=$(curl -k -X POST "$TOKEN_ENDPOINT" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "client_id=$CLIENT_ID&client_secret=$CLIENT_SECRET&grant_type=client_credentials")
 
ACCESS_TOKEN=$(echo "$response" | grep -oE '"access_token":"[^"]+"' | sed -E 's/"access_token":"([^"]+)"/\1/')
 
# Consume API proxy 
product_resp=$(curl -k -X GET -w "\n%{http_code}" "$API_ENDPOINT" \
   -H "Authorization: Bearer $ACCESS_TOKEN" \
   -G -d "\$select=ID,Name,Price" \
   -d "\$top=1" )
 
# Print result
http_status=$(echo "$product_resp" | tail -n1)
echo "HTTP Status: $http_status"
echo "$product_resp" | head -n 5