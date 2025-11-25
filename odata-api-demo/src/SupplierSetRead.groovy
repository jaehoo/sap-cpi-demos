import com.sap.gateway.ip.core.customdev.util.Message;
import java.util.HashMap;
import org.apache.olingo.odata2.api.uri.UriInfo;
import com.sap.gateway.ip.core.customdev.logging.*;
def Message processData(Message message) {
	def uriInfo = message.getHeaders().get("UriInfo");
	
	def messageLog = messageLogFactory.getMessageLog(message)
    def headers = message.getHeaders()
    def properties = message.getProperties()
    def targetEntityName = uriInfo.getTargetEntitySet().getName();
    def startEntityName = uriInfo.getStartEntitySet().getName();  
    
    // Print Entities as prop to validate flow
    messageLog.setStringProperty("NavigationEntities",
    "Start entity:"+startEntityName+ " Target:"+targetEntityName)
	log.logErrors(LogMessage.TechnicalError, "Navigation request from source "
	+ startEntityName + " to target " +targetEntityName);
	
	//Handle Navigation request from ProductSet to SupplierSet
    if(!targetEntityName.equals(startEntityName)){
        
        messageLog.setStringProperty("Request handling", "ProductSet/Supplier");
        messageLog.setBooleanProperty("isNavProp", true);
        message.setHeader("isNavProp", true);
        
        // Retrieve navigation segments from URI info
        def navSegments = uriInfo.getNavigationSegments();
       
        if (!navSegments.isEmpty()) {
            
             //def navSegmentsStr = navSegments.collect { it.getName() }.join("/");
            navSegmentsStr = navSegments.collect { segment ->
                    segment.getEntitySet() != null ?
                        segment.getEntitySet().getName() :
                        segment.getProperty().getName()
                }.join("/")
            
            message.setHeader("NavigationSegments", navSegmentsStr);
            messageLog.setStringProperty("NavigationSegments", navSegmentsStr);
            
            
            def keyPredList = uriInfo.getKeyPredicates()
            def productId = keyPredList.size() > 0 ? keyPredList.get(0).getLiteral() : null
            message.setHeader("Key_ID", productId);
            
            messageLog.setStringProperty("NAV", "Navigating to Supplier of product with key: " + productId)
            log.logErrors(LogMessage.TechnicalError, "Navigating to Supplier of product with key: " + productId);
            
        }

        
    }
    else{ //Handle request to SupplierSet
            
    	messageLog.setStringProperty("Request handling", "SupplierSet");
    	messageLog.setBooleanProperty("isNavProp", false);
    	message.setHeader("isNavProp", false);
    	
    	def keyPredList = uriInfo.getKeyPredicates();				
		def k=0;

		for(item in keyPredList)
		{
			log.logErrors(LogMessage.TechnicalError, (++k) 
			+ " Key Predicate value for property "
			+ item.getProperty().getName() +" is: "+ item.getLiteral());
			message.setHeader("Key_"+item.getProperty().getName(),item.getLiteral());
			def productId = item.getLiteral()
		}	
		
    }
	

	return message;
}

