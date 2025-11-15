package Kodnest;

class StramFeature{
	void skipIntro() {
		try {
			int[] episodes = new int[5];
			System.out.println(episodes[10]);
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}

public class printStackTrack {
 public static void main(String[] args) {
	StramFeature feature = new StramFeature();
	feature.skipIntro();
}
}
