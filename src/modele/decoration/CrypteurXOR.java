package modele.decoration;

import modele.Message;

public class CrypteurXOR extends Message{
	protected Message message;
	protected String texte;
	
	public CrypteurXOR(Message message) {
		super();
		this.message = message;
		//this.getTexte();
		this.crypter();
	}
	
	public String getAuteur() {
		return this.message.getAuteur();
	}
	public void setAuteur(String auteur) {
		this.message.setAuteur(auteur);
	}
	public String getTexte() {
		return this.texte;
	}
	public void setTexte(String texte) {
		this.message.setTexte(texte);
		this.texte = texte;
	}
	
	public void crypter() {
		byte[] octets = message.getTexte().getBytes();
		byte[] nouvelles = new byte[octets.length];
		
		for(int pos = 0; pos < octets.length; pos++) {
			byte octet = octets[pos];
			byte nouveau = (byte)(octet ^ 'X');
			nouvelles[pos] = nouveau;
		}
		this.texte = new String(nouvelles);
	}
	
}
