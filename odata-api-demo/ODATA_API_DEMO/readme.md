# OData API Demo project

Use this project as reference with their resources to build an OData API, this project shows how to configure the CRUD operations and consume each one to expose the public OData service using the SAP Cloud Integration with the API artifact.  You could [read my full article here](https://jaehoo.wordpress.com/2025/11/11/sap-integration-suite-how-to-expose-odata-api-using-cloud-integration/).

![ODATA DEMO API](./api_screenshot.png "ODATA API DEMO")


## Directory content

This is the content of this repository:

 - **src**: Contains groovy scripts, xsd files, xslt mappings and edmx definitions.
 - **test**: Configured hoppscoth project to make requests to the API and also an single bash script as demo.
 - **bin**: OData API artifact to be imported into SAP Integration Suite


 ## Querying data from Public OData Service (V2)

Remember the public OData service has published two endopints, one for read only and another for write operations (it requires a random string to create the session).

```bash
# Read-Only service
https://services.odata.org/V2/OData/OData.svc/
 
# Read-Write service
https://services.odata.org/V2/(S(RANDOM_STRING_HERE))/OData/OData.svc/
```

### URL examples to request data

Here are some examples to querying data, use it as reference to test to the OData service from your web browser or any http client:

```text
# Query data with select command (Products)
<<baseURL>>/Products?$select=ID,Description
<<baseURL>>/Products(1)?$select=ID,Description,Price
<<baseURL>>/Products(1)

# Query data with filter
<<baseURL>>/Products?$filter=ID eq 1
<<baseURL>>/Products?$filter=Rating eq 3
<<baseURL>>/Products?$filter=Rating eq 3 and Price lt 5.0

# Query data with filter and select
<<baseURL>>/Products?$filter=Rating eq 3&$select=ID,Price,Rating

# Query data with TOP
<<baseURL>>/Products?$top=1

# Read with navigation
<<baseURL>>/Products(1)/Supplier

# Query with expand
<<baseURL>>/Products?$expand=Supplier&$select=ID,Name,Supplier/ID,Supplier/Name&$top=1
```

### CRUD operations

Use the folowing bash commands to test the CRUD operations:

```bash
# Setting the service url as variable in write mode
END_POINT="https://services.odata.org/V2/(S(kuztzqw05wtmnx5qdvrvgyqq))/OData/OData.svc"

# -------------------------------------------------------------------
# Create (POST) resource 
	 
response=$(curl -s -X POST "$END_POINT/Products" \
  -H "Content-Type: application/json; charset=utf-8" \
  --data-binary @- <<EOF
{
  "ID": 141,
  "Name": "Nuevo Producto",
  "Description": "Descripción del nuevo producto",
  "ReleaseDate": "2025-10-03T00:00:00",
  "DiscontinuedDate": null,
  "Rating": 5,
  "Price": "199.99"
}
EOF
)
 
# Recover product ID from response
 
PRODUCT_ID=$(echo "$response" | xmllint --xpath 'string(//*[local-name()="ID" and namespace-uri()="http://schemas.microsoft.com/ado/2007/08/dataservices"])' -)
 
echo $PRODUCT_ID

# -------------------------------------------------------------------
# QUERY (GET)

curl "$END_POINT/Products($PRODUCT_ID)" \
 -G --data-urlencode "\$select=ID,Name,Description,Price"

# -------------------------------------------------------------------
# UPDATE (PUT)

curl -X PUT "$END_POINT/Products($PRODUCT_ID)" \
-H "Content-Type: application/json; charset=utf-8" \
--data-binary @- <<EOF
    {
      "ID": $PRODUCT_ID,
      "Name": "----NEW PRODUCT NAME-----",
      "Description": "Descripción del nuevo producto",
      "ReleaseDate": "2025-10-03T00:00:00",
      "DiscontinuedDate": null,
      "Rating": 5,
      "Price": "199.99"
    }
EOF

# -------------------------------------------------------------------
# PATCH (MERGE)

curl -X MERGE "$END_POINT/Products($PRODUCT_ID)" \
-H "Content-Type: application/json; charset=utf-8" \
-d '{ "Price": "299.99" }'

# -------------------------------------------------------------------
# DELETE
	
curl -X DELETE "$END_POINT/Products($PRODUCT_ID)"
```

### Querying data to OData API

There is an http project configured with all request to test your OData API publised in SAP Integration Suite.

Import the file `test/hoppscotch-personal-collections.json` in the Hoppscotch tool to use it, don't forget to configure the variables before to execute the requests.

It contains two directories:

 - **ODATA_API_DEMO**: contains the requests to consume the OData API published in SAP Integration Suite
 - **Public OData Service V2**: contains the example requests to consume the puclic service

![Hoppscotch tool](./hoppscotch_preview.png "Hoppscotch tool")



## Configuration of OData Data Sources

Use the following configuration in each OData receiver adataper for the corresponding iflows.

### ProductSet Data Source configuration

#### QUERY (GET) - $top,$skip

	Operation Details:	Query (GET)
	Resource Path:		Products
	Query Options:		${header.odataURI}
	Content Type:		JSON

#### QUERY (GET) - $filter, $orderby, $expand

	Operation Details:	Query (GET)
	Resource Path:		Products
	Query Options:		${header.odataURI}
	Content Type:		JSON

#### CREATE (POST)

	Operation Details:	Create (POST)
	Resource Path:		Products
	Fields:				ID,Name,Description,ReleaseDate,DiscontinuedDate,Rating,Price
	Content Type:		JSON

#### READ (GET) 

	Operation Details:	Read (GET)
	Resource Path:		Products(ID=${header.Key_ID})
	Query Options:		$select=ID,Name,Description,ReleaseDate,DiscontinuedDate,Rating,Price
	Content Type:		JSON

#### UPDATE (PUT)

	Operation Details:	Update (PUT)
	Resource Path:		Products(ID=${header.Key_ID})
	Fields:				ID,Name,Description,ReleaseDate,DiscontinuedDate,Rating,Price
	Content Type:		JSON

#### DELETE (DELETE)

	Operation Details:	Delete (DELETE)
	Resource Path:		Products(ID=${header.Key_ID})
	Content Type:		Atom


### SupplierSet Data Source configuration

#### READ (GET) 

	Operation Details:	Read (GET)
	Resource Path:		Suppliers(ID=${header.Key_ID})
	Query Options:		$select=ID,Name,Concurrency,Address
	Content Type:		Atom

#### HTTP ADAPTER

	Address:	https://services.odata.org/V2/(S(kuztzqw05wtmnx5qdvrvgyqq))/OData/OData.svc/Products(ID=${header.Key_ID})/Supplier
	Method:		GET	


### Function Import Data Source configuration


#### QUERY (GET) 

	Operation Details:	Query (GET)
	Resource Path:		Products
	Query Options:		$select=ID,Name,Description,ReleaseDate,DiscontinuedDate,Rating,Price&$filter=Rating ge ${header.rating}
	Content Type:		JSON

