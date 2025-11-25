import com.sap.gateway.ip.core.customdev.util.Message;
import java.util.HashMap;
import org.apache.olingo.odata2.api.uri.UriInfo;
import com.sap.gateway.ip.core.customdev.logging.*; 
def Message processData(Message message) {
	def uriInfo = message.getHeaders().get("UriInfo");	
	def funcImpParams = uriInfo.getFunctionImportParameters();
	if(funcImpParams  != null && !funcImpParams.isEmpty()){
	    log.logErrors(LogMessage.TechnicalError, "FunctionImport"+funcImpParams);
	    def k=0;
		for(item in funcImpParams)
		{
			log.logErrors(LogMessage.TechnicalError, "Functionimport Param "+(++k)
			+" : "+ item.getKey()+" = "+item.getValue().getLiteral());
			message.setHeader(item.getKey(),item.getValue().getLiteral());
		}
	}
	return message;
}