package it.unibs.ctf.client.model;

public interface GameModelListener {
	public void modelChanged(ClientModel model);
	public void mapChanged(ClientModel model);
}
