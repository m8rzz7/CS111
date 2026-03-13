/*************************************************************************
 *  Compilation:  javac RURottenTomatoes.java
 *  Execution:    java RURottenTomatoes
 *
 *  @author: Marz Pino
 *
 * RURottenTomatoes creates a 2 dimensional array of movie ratings 
 * from the command line arguments and displays the index of the movie 
 * that has the highest sum of ratings.
 *
 *  java RURottenTomatoes 3 2 5 2 3 3 4 1
 *  0
 *************************************************************************/

public class RURottenTomatoes {
    public static void main(String[] args) {
		int reviewers = Integer.parseInt(args[0]);
		int numMovies = Integer.parseInt(args[1]);
		int [] ratings = new int [args.length -2];
		int [][] reviews = new int [reviewers][numMovies];

		for(int i = 0; i < ratings.length; i ++){
			ratings[i] = Integer.parseInt(args[i + 2]);
		}

		int i = 0;
		for (int row = 0; row < reviewers; row ++){
			for (int col = 0; col < numMovies; col ++){
				reviews[row][col] = ratings[i];
				i ++;
			}
		}

		int movie = 0;
		int [] sums = new int[numMovies];
		int sum = 0;
		for (int col = 0; col < numMovies; col ++){
			for (int row = 0; row < reviewers; row ++){
				sum += reviews[row][col];
				sums[movie] = sum;
			}
			movie ++;
			sum = 0;
		}

		int max = sums[0];
		int maxIndex = 0;
		for(int n = 0; n < sums.length; n ++){
			if (sums[n] > max){
				max = sums[n];
				maxIndex = n;
			}
		}
		System.out.println(maxIndex);
	}
}
