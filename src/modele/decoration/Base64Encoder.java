package modele.decoration;

import java.util.Base64;

import modele.Message;

public class Base64Encoder extends Message{
	
	protected Message message;
	protected String texte;
	
	public Base64Encoder(Message message) {
		super();
		this.message = message;
		//this.getTexte();
		this.encoder();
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
	
	public void encoder() {
		Base64.Encoder encoder = Base64.getEncoder();
		
		byte[] bytes = this.message.getTexte().getBytes(java.nio.charset.StandardCharsets.UTF_8);
		this.texte = encoder.encodeToString(bytes);	 
	}
	
}
