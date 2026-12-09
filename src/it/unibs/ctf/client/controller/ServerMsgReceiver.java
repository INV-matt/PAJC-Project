package it.unibs.ctf.client.controller;

import it.unibs.ctf.common.ServerMsg;

public interface ServerMsgReceiver {
	public void receiveServerMsg(ServerMsg msg);
}
