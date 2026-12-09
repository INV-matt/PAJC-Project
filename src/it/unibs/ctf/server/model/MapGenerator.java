package it.unibs.ctf.server.model;

import it.unibs.ctf.common.Globals;

public class MapGenerator {
	private MapGenerator() {}
	
	private static WorldTile[][] map; // TODO: consider using hashmap
	
	private static void mazeConnect(int sX, int sY, int eX, int eY, float prob) {
		if (map == null) return;
		
		while (sX < eX || sY < eY){
			map[Math.min(sX, eX)][Math.min(sY, eY)] = new WorldTile(0, 0, 0);
			
			if (sX == eX) sY++;
			else if (sY == eY) sX++;
			else {
				if (Globals.rnd.nextFloat() <= prob) sX++;
				else sY++;
			}
		}
	}
	private static void mazeReverseConnect(int sX, int sY, int eX, int eY, float prob) {
		if (map == null) return;
		
		while (sX > eX || sY > eY){
//			System.out.println(sX + " " + sY);
			map[Math.max(sX, eX)][Math.max(sY, eY)] = new WorldTile(0, 0, 0);
			
			if (sX == eX) sY--;
			else if (sY == eY) sX--;
			else {
				if (Globals.rnd.nextFloat() <= prob) sX--;
				else sY--;
			}
		}
	}
	
	public static WorldTile[][] randomMaze(int width, int height, int paths, int randomSteps){
		map = new WorldTile[width][height];
		for (int c = 0; c < width; ++c) {
			for (int r = 0; r < height; ++r) {
				map[c][r] = new WorldTile(1, 1, 1);
			}
		}
		
		for (int i = 0; i < paths / 2; ++i) {
			mazeConnect(1, 1, width - 2, height - 2, 0.35f);
			mazeConnect(1, 1, width - 2, height - 2, 0.65f);
			mazeReverseConnect(width - 2, height - 2, 1, 1, 0.35f);
			mazeReverseConnect(width - 2, height - 2, 1, 1, 0.65f);

		}
		
		for (int i = 0; i < randomSteps; ++i) {
			int r = Globals.rnd.nextInt(1, height - 1);
			int c = Globals.rnd.nextInt(1, width - 1);
			map[c][r] = new WorldTile(0, 0, 0);
		}
		
		return map;
	}
}
