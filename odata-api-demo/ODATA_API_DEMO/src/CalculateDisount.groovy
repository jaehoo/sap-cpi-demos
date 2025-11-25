import com.sap.gateway.ip.core.customdev.util.Message

def Message processData(Message message) {
    
    def map = message.getHeaders();
    def queryString = map.get("CamelHttpQuery");
    
    def productId = ""
    def quantity = 0

    // Parse query string into a map
    print (queryString.split('&'))
    def params = [:]
    queryString.split('&').each { param ->
        def (key, value) = param.split('=', 2)
        params[key] = value
        
    }

    // Access individual parameter values
    productId = params['ProductID']
    print "productId: ${productId}"
    quantity = params['Quantity'].toDouble()
    print "quantity: ${quantity}"

    // Simple business logic: calculate discount percentage based on quantity
    def discount = 0.0
    if (quantity > 10) {
        discount = 15.0
    } else if (quantity > 5) {
        discount = 10.0
    } else {
        discount = 5.0
    }

    message.setBody("<value>${discount}</value>")
    message.setHeader("Content-Type", "text/plain")
    

    return message
}
