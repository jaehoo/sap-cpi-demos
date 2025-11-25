import com.sap.gateway.ip.core.customdev.util.Message;
import java.util.HashMap;
import org.apache.olingo.odata2.api.uri.UriInfo;
import com.sap.gateway.ip.core.customdev.logging.*;
def Message processData(Message message) {

    def messageLog = messageLogFactory.getMessageLog(message)
    def headers = message.getHeaders()
    def properties = message.getProperties()
    def uriInfo = message.getHeaders().get("UriInfo");        
    def keyPredList = uriInfo.getKeyPredicates();
    
    def k=0;
    for(item in keyPredList)
    {
        log.logErrors(LogMessage.TechnicalError, (++k) +
        " Key Predicate value for property "+
        item.getProperty().getName()+" is: "+ item.getLiteral());
        message.setHeader("Key_"+item.getProperty().getName(),item.getLiteral());
    }   
    
    def targetEntityName = uriInfo.getTargetEntitySet().getName();
    def startEntityName = uriInfo.getStartEntitySet().getName();    
    
    log.logErrors(LogMessage.TechnicalError, "Start Entity: " + startEntityName);
    log.logErrors(LogMessage.TechnicalError, "Target Entity: " + targetEntityName);
    
    messageLog.setStringProperty("X_ENTITY", "Start entity:"+startEntityName+ " Target:"+targetEntityName)
    
    
    return message;
}