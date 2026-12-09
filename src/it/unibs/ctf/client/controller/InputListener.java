package it.unibs.ctf.client.controller;

public interface InputListener {
	public void inputChanged(
		boolean up, boolean down, 
		boolean left, boolean right,
		boolean shoot
	);
}
