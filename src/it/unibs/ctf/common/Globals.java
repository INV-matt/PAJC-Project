package it.unibs.ctf.common;

import java.util.Random;

public class Globals {
	private Globals(){}
	
	public static final int TILE_SIZE = 32;
	public static final int WIDTH_TILES = 64;
	public static final int HEIGHT_TILES = 64;
	public static final int WORLD_WIDTH = TILE_SIZE * WIDTH_TILES;
	public static final int WORLD_HEIGHT = TILE_SIZE * HEIGHT_TILES;
	
	public static final float SCREEN_SCALE = 4f;

	public static final float SENSITIVITY = 0.01f;
	
	public static final int PORT = 1234;
	public static final int TPS = 30; 
	public static final int MAX_PLAYERS = 8;
	
	
	public static final Random rnd = new Random();

}
