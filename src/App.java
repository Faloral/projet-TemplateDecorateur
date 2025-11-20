import modele.Message;
import modele.decoration.Base64Encoder;
import modele.decoration.MessageUnicode;
import modele.decoration.CrypteurXOR;

public class App {
	
	public static void main(String[] args) {
		
		Message secret = new Message("Vive l'hiver");
		System.out.println(secret.getTexte());	
		
		Message secretBase64 = new Base64Encoder(secret);
		System.out.println(secretBase64.getTexte());
		
		Message messageRot1 = new MessageUnicode(secret);
		System.out.println(messageRot1.getTexte());
		
		Message messageXOR = new CrypteurXOR(secret);
		System.out.println(messageXOR.getTexte());
		Message doubleMessageXOR = new CrypteurXOR(messageXOR);
		System.out.println(doubleMessageXOR.getTexte());
		}
}
