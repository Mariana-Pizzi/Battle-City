package modelo.entidades.Config;

import modelo.excepciones.ValidacionXMLException;
import modelo.interfaces.ValidableXML;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.SchemaFactory;
import java.io.IOException;
import java.io.InputStream;

public class ValidadorXML implements ValidableXML {
    @Override
    public void validar(InputStream xml, InputStream xsd, String systemId) {
        try {
            var validator = SchemaFactory
                    .newInstance(javax.xml.XMLConstants.W3C_XML_SCHEMA_NS_URI)
                    .newSchema(new StreamSource(xsd))
                    .newValidator();

            var src = new StreamSource(xml);
            src.setSystemId(systemId);
            validator.validate(src);

        } catch (SAXParseException e) {
            String msg = "XML inválido en " + systemId + ":" + e.getLineNumber() + ":" + e.getColumnNumber() +
                    " -> " + e.getMessage();
            throw new ValidacionXMLException(msg, e);
        } catch (SAXException | IOException e) {
            throw new ValidacionXMLException("XML inválido en " + systemId + ": " + e.getMessage(), e);
        }
    }
}
