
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
    
    def keyPredList = uriInfo.getKeyPredicates();               
    def k=0;

    for(item in keyPredList)
    {
        log.logErrors(LogMessage.TechnicalError, (++k) 
        + " Key Predicate value for property "+item.getProperty().getName()
        +" is: "+ item.getLiteral());
        message.setHeader("Key_"+item.getProperty().getName(),item.getLiteral());
    }   
    
    log.logErrors(LogMessage.TechnicalError, "URI value:"+ odataURI.toString());

    //Set Headers
    message.setHeader("odataEntity",entityName);
    //message.setHeader("odataURI",odataURI.toString());

    return message;
}