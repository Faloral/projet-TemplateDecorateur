package modele.decoration;

import modele.Message;

public class MessageUnicode extends Message{
	protected Message message;
	protected String texte;
	
	public MessageUnicode(Message message) {
		super();
		this.message = message;
		//this.getTexte();
		this.rotationner();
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
	
	public void rotationner() {
		char[] lettres = message.getTexte().toCharArray();
		this.texte = "";
		for (int pos = 0; pos < lettres.length; pos++) {
			char lettre  = lettres[pos];
			int lettreUnicode = (int) lettre;
			
			this.texte += lettreUnicode;
		}
	}
}
