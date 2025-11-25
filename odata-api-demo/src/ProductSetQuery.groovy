import com.sap.gateway.ip.core.customdev.util.Message;
import java.util.HashMap;
import org.apache.olingo.odata2.api.uri.UriInfo;
import com.sap.gateway.ip.core.customdev.logging.*; 

def Message processData(Message message) {
	def uriInfo = message.getHeaders().get("UriInfo");
	def odataURI = new StringBuilder();
	def urlDelimiter = "&";
	def urlConcat = "?";
	def entityName = uriInfo.getTargetEntitySet().getName();
	log.logErrors(LogMessage.TechnicalError, "Entity Name::"+entityName);
	if (uriInfo.getTop() != null){
		def top = uriInfo.getTop();
		if(odataURI.size()!=0)
			odataURI.append(urlDelimiter);
		odataURI.append("\$top=").append(top);
		log.logErrors(LogMessage.TechnicalError, "Top value:"+top);
	}
	if (uriInfo.getSkip() != null){
		def skip = uriInfo.getSkip();
		if(odataURI.size()!=0)
			odataURI.append(urlDelimiter);
		odataURI.append("\$skip=").append(skip);
		log.logErrors(LogMessage.TechnicalError, "Skip value:"+skip);
	}
	if(uriInfo.getFilter() != null){
       
      // Extract the filter expression string
      def filter = uriInfo.getFilter().getUriLiteral()
       
      if(odataURI.size()!=0)
          odataURI.append(urlDelimiter);
      odataURI.append("\$filter=").append(filter);
      log.logErrors(LogMessage.TechnicalError, "Filter value: "+filter);
  }
    if(uriInfo.getOrderBy() != null){
        def orderBy = uriInfo.getOrderBy().getExpressionString();
        if(odataURI.size()!=0)
            odataURI.append(urlDelimiter);
        odataURI.append("\$orderby=").append(orderBy);
        log.logErrors(LogMessage.TechnicalError, "orderby value: "+orderBy);
    }   
    if(uriInfo.getExpand() != null){
        def expandList = uriInfo.getExpand();
        def expandValue;
        log.logErrors(LogMessage.TechnicalError, "expandList size: "+expandList.size());
        if(expandList.size()!=0){
            odataURI.append(urlDelimiter);
            for(item in expandList){
                if(item.size() > 0){
                    for(navSegments in item){
                            expandValue = navSegments.getNavigationProperty().getName();  
                    }
                }
            }
            odataURI.append("\$expand=").append(expandValue);
            log.logErrors(LogMessage.TechnicalError, "expand value: "+expandValue);
        }
    }

	log.logErrors(LogMessage.TechnicalError, "URI value:"+ odataURI.toString());

	//Set Headers
	message.setHeader("odataEntity",entityName);
	message.setHeader("odataURI",odataURI.toString());

	return message;
}