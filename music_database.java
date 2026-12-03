/*Computer FSE - Music Databse, 
arianna wallace, 
may 26 2025*/


import java.util.*;
import java.io.*;
import java.nio.file.*;


public class Main {
    //gobal variables:
    //stores the value of every category, and its global
    public static ArrayList<String> songNameData = new ArrayList<String>();
    //keeps record of the duplicate song titles
    public static int duplicate=0;
    //initilize global database
    public static String[][] database = new String[103][7];
    
    //methods for menu funcition
    //writes array to file
    public static void writeArrayToFile(String[][] database, String dataBase){
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("dataBase.txt"));
                for(int row=0;row < songNameData.size()+1; row++){
                    for(int col=0; col < 7;col++){
                        if (database[row][col] == null){
                            //do nothing
                        } else {
                            writer.write(database[row][col]);
                            writer.newLine();
                        }
                    }
                }
            writer.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
    //loads the file
    public static String[][] loadFile(String[][] database, String dataBase) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(dataBase));
            String line;
            int row =0;
            int col=0;
            //reading file
            while ((line = reader.readLine()) != null) {
                //removing unwanted duplicates and song names
                if (!songNameData.contains(database[row][0])) {
                    songNameData.add(database[row][0]);
                    songNameData.remove("Name");
                    songNameData.remove(null);
                }
                //adding file to data base
                database[row][col] = line;
                col+=1;
               
                if (col>=7){
                row +=1;
                col=0;
                }
            }
        reader.close();
        } catch (IOException e) {
            //System.err.println("An IOException occurred: " + e.getMessage());
            //e.printStackTrace();
        }
    return database;
   }
    //adds songs 
    public static void add(){
        //variables
        int row=1;
        int column=0;
        int dataBaseSpace=0;
        String choice="y";
        String choice1="n";
        String songName;
        String rating;
        String genre;
        String artist;
        String album;
        String year;
        String duration;
        
        //set row number
        row = songNameData.size()+1;
        
        //scanner
        Scanner input = new Scanner(System.in);
        
        //running the add while there is space in the array
        while (dataBaseSpace!=101){
            if (choice.equals("y")){
                System.out.println("Whats the name of the song?");
                songName = input.nextLine();
                //checking for songs with the same name
                if (songNameData.contains(songName)){
                    System.out.println("You have a song with the same name, would you still like to add this song? (press y for adding the song, n for returing to menu)");
                    choice1=input.nextLine();
                    if (choice1.equals("y")){
                        //adding a number to differentiate the songs
                        duplicate += 1;
                        songNameData.add(songName + "("+duplicate+")");
                        System.out.println("Song name change to: "+songName + "("+duplicate+")");
                        songName=songName+"("+duplicate+")";
                        database[row][column]=songName;
                        column=1;
                        System.out.println("Whats your rating?");
                        rating = input.nextLine();
                        database[row][column]=rating;
                        column=2;
                        System.out.println("Whats is the genre?");
                        genre = input.nextLine();
                        database[row][column]=genre;
                        column=3;
                        System.out.println("who is the artist?");
                        artist = input.nextLine();
                        database[row][column]=artist;
                        column=4;
                        System.out.println("Whats is the album?");
                        album = input.nextLine();
                        database[row][column]=album;
                        column=5;
                        System.out.println("Whats is the year?");
                        year = input.nextLine();
                        database[row][column]=year;
                        column=6;
                        System.out.println("Whats is the duration?");
                        duration = input.nextLine();
                        database[row][column]=duration;
                        dataBaseSpace+=1;
                        column=0;
                    } else {
                        break;
                    }
                } else {
                        songNameData.add(songName);
                        database[row][column]=songName;
                        column=1;
                        System.out.println("Whats your rating?");
                        rating = input.nextLine();
                        database[row][column]=rating;
                        column=2;
                        System.out.println("Whats is the genre?");
                        genre = input.nextLine();
                        database[row][column]=genre;
                        column=3;
                        System.out.println("who is the artist?");
                        artist = input.nextLine();
                        database[row][column]=artist;
                        column=4;
                        System.out.println("Whats is the album?");
                        album = input.nextLine();
                        database[row][column]=album;
                        column=5;
                        System.out.println("Whats is the year?");
                        year = input.nextLine();
                        database[row][column]=year;
                        column=6;
                        System.out.println("Whats is the duration?");
                        duration = input.nextLine();
                        database[row][column]=duration;
                        dataBaseSpace+=1;
                        column=0;
                    }
                row = songNameData.size() + 1;
                System.out.println("Would you like to add another or return to menu? (press y for adding a song, n for returing to menu)" );
                choice=input.nextLine();
            } else {
                break;
            }
        }
    }
    //removes song by name
    public static void remove(){
       Scanner input = new Scanner(System.in);
       String song;
       int numSong;
       System.out.println("What song would you like to remove, please spell the exact name");
       System.out.println("Available Names:"+songNameData);
       song = input.nextLine();
       numSong=songNameData.indexOf(song) + 1;
       //set the removed song to null
       database[numSong][0]="null";
       database[numSong][1]="null";
       database[numSong][2]="null";
       database[numSong][3]="null";
       database[numSong][4]="null";
       database[numSong][5]="null";
       database[numSong][6]="null";
       numSong-=1;
       songNameData.remove(numSong);
    }
    //print the database
    public static void printDatabase(){
        try {
            for ( int t = 0; t < database.length; t++) {
                System.out.println("");
            for (int i=0;i < 7; i++) {
                if (database[t][i].equals("null")){
                   //do nothing 
                } else {
                    System.out.print(database[t][i] + "\n   ");
                }
           }
          }
        } catch (Exception e) {
            //print exception
        }
        System.out.println("");
    }
    //change information in a song
    public static void changeInfo(){
       Scanner input = new Scanner(System.in);
       
       int numSong;
       int choice;
       String song;
       String name;
       String rating;
       String genre;
       String artist;
       String album;
       String year;
       String duration;
       
       System.out.println("What song would you like to change the information for, please spell the exact name");
       System.out.println("Available Names:"+songNameData);
       song = input.nextLine();
       numSong=songNameData.indexOf(song) + 1;
       System.out.println("What category would you liked changed?");
       System.out.println("1. Name\n2. Rating\n3. Genre\n4. Artist\n5. Album\n6. Year\n7. Duration");
       choice=input.nextInt();
       //sets new values
       if (choice==1){
           System.out.println("Whats the new name?");
           name =input.next();
           database[numSong][0]=name;
       }
       if (choice==2){
           System.out.println("Whats the new rating?");
           rating =input.next();
           database[numSong][1]=rating;
       }
       if (choice==3){
           System.out.println("Whats the new genre?");
           genre =input.next();
           database[numSong][2]=genre;
       }
       if (choice==4){
           System.out.println("Whats the new artist?");
           artist =input.next();
           database[numSong][3]=artist;
       }
       if (choice==5){
           System.out.println("Whats the new album?");
           album =input.next();
           database[numSong][4]=album;
       }
       if (choice==6){
           System.out.println("Whats the new year?");
           year =input.next();
           database[numSong][5]=year;
       }
       if (choice==7){
           System.out.println("Whats the new duration?");
           duration =input.next();
           database[numSong][6]=duration;
       }
    }
    //search function
    public static void search(){
        Scanner input = new Scanner(System.in);
        int search;
        int index=0;
        int name1;
        String n;
        String r;
        String g;
        String a;
        String al;
        String y;
        String d;

        System.out.println("What would you like to search for?\n1. Name\n2. Rating\n3. Genre\n4. Artist\n5. Album\n6. Year\n7. Duration");
        search = input.nextInt();
        switch (search) {
	        case 1:
		        System.out.println("What name are you looking for?");
                System.out.println("Available Names:"+songNameData);
                n = input.next();
                name1=songNameData.indexOf(n) + 1;
                System.out.println("\n");
                System.out.println("Name: "+database[name1][0]);
                System.out.println("Rating: "+database[name1][1]);
                System.out.println("Genre: "+database[name1][2]);
                System.out.println("Artist: "+database[name1][3]);
                System.out.println("Album: "+database[name1][4]);
                System.out.println("Year: "+database[name1][5]);
                System.out.println("Duration: "+database[name1][6]);
                System.out.println("\n");
		    break;
	        case 2:
	            System.out.println("What rating are you looking for?");
	            r = input.next();
		        for ( int t = 0; t < database.length; t++) {
                    if (database[t][1] == null){
                    } else if (database[t][1].equals(r)){
                        index = t;
                        System.out.println("\n");
                        System.out.println("Name: "+database[index][0]);
                        System.out.println("Rating: "+database[index][1]);
                        System.out.println("Genre: "+database[index][2]);
                        System.out.println("Artist: "+database[index][3]);
                        System.out.println("Album: "+database[index][4]);
                        System.out.println("Year: "+database[index][5]);
                        System.out.println("Duration: "+database[index][6]);
                        System.out.println("\n");
                    }
		        }
		    break;
		    case 3:
	            System.out.println("What genre are you looking for?");
	            g = input.next();
		        for ( int t = 0; t < database.length; t++) {
                    if (database[t][2] == null){
                    } else if (database[t][2].equals(g)){
                        index = t;
                        System.out.println("\n");
                        System.out.println("Name: "+database[index][0]);
                        System.out.println("Rating: "+database[index][1]);
                        System.out.println("Genre: "+database[index][2]);
                        System.out.println("Artist: "+database[index][3]);
                        System.out.println("Album: "+database[index][4]);
                        System.out.println("Year: "+database[index][5]);
                        System.out.println("Duration: "+database[index][6]);
                        System.out.println("\n");
                    }
		        }
		    break;
		    case 4:
	            System.out.println("What artist are you looking for?");
	            a = input.next();
		        for ( int t = 0; t < database.length; t++) {
                    if (database[t][3] == null){
                    } else if (database[t][3].equals(a)){
                        index = t;
                        System.out.println("\n");
                        System.out.println("Name: "+database[index][0]);
                        System.out.println("Rating: "+database[index][1]);
                        System.out.println("Genre: "+database[index][2]);
                        System.out.println("Artist: "+database[index][3]);
                        System.out.println("Album: "+database[index][4]);
                        System.out.println("Year: "+database[index][5]);
                        System.out.println("Duration: "+database[index][6]);
                        System.out.println("\n");
                    }
		        }
		    break;
		    case 5:
	            System.out.println("What album are you looking for?");
	            al = input.next();
		        for ( int t = 0; t < database.length; t++) {
                    if (database[t][4] == null){
                    } else if (database[t][4].equals(al)){
                        index = t;
                        System.out.println("\n");
                        System.out.println("Name: "+database[index][0]);
                        System.out.println("Rating: "+database[index][1]);
                        System.out.println("Genre: "+database[index][2]);
                        System.out.println("Artist: "+database[index][3]);
                        System.out.println("Album: "+database[index][4]);
                        System.out.println("Year: "+database[index][5]);
                        System.out.println("Duration: "+database[index][6]);
                        System.out.println("\n");
                    }
		        }
		    break;
		    case 6:
	            System.out.println("What year are you looking for?");
	            y = input.next();
		        for ( int t = 0; t < database.length; t++) {
                    if (database[t][5] == null){
                    } else if (database[t][5].equals(y)){
                        index = t;
                        System.out.println("\n");
                        System.out.println("Name: "+database[index][0]);
                        System.out.println("Rating: "+database[index][1]);
                        System.out.println("Genre: "+database[index][2]);
                        System.out.println("Artist: "+database[index][3]);
                        System.out.println("Album: "+database[index][4]);
                        System.out.println("Year: "+database[index][5]);
                        System.out.println("Duration: "+database[index][6]);
                        System.out.println("\n");
                    }
		        }
		    break;
		    case 7:
	            System.out.println("What duration are you looking for?");
	            d = input.next();
		        for ( int t = 0; t < database.length; t++) {
                    if (database[t][6] == null){
                    } else if (database[t][6].equals(d)){
                        index = t;
                        System.out.println("\n");
                        System.out.println("Name: "+database[index][0]);
                        System.out.println("Rating: "+database[index][1]);
                        System.out.println("Genre: "+database[index][2]);
                        System.out.println("Artist: "+database[index][3]);
                        System.out.println("Album: "+database[index][4]);
                        System.out.println("Year: "+database[index][5]);
                        System.out.println("Duration: "+database[index][6]);
                        System.out.println("\n");
                    }
		        }
		    break;
		    
	        default:
		        System.out.println("Not in database");
        } 
        
    }
    
    public static void main(String[] args) throws IOException{
    
    //set up scanner
    Scanner input1 = new Scanner(System.in);
    
    //variables 
    String userName;
    String pass;
    int row=0;
    int attempt=3;
    int choice=0;
    
    //set titles for database
    database[0][0]="Name";
    database[0][1]="Rating";
    database[0][2]="Genre";
    database[0][3]="Artist";
    database[0][4]="Album";
    database[0][5]="Year";
    database[0][6]="Duration";
    
    //login system
    System.out.println("* if you would like an account, please contact databaseAdmin@myDatabase.com with user name and password, then wait 24 hours for your request to be processed, thanks!* ");
    System.out.println("Enter The Username:___________ ");
    userName =input1.nextLine();
    do {
        //checks if user name is a vaild option
        if (userName.equals("Arianna")||userName.equals("Olivia")||userName.equals("Campbell") ){
            //if is do nothing
            
            if (userName.equals("Arianna")){
                //checks password of user name
                System.out.println("Enter The Password:_____________");
                pass=input1.nextLine();
                attempt-=1;
                if (pass.equals("35Willow")){
                    System.out.println("Access Granted! Welcome to The Database");
                    attempt=3;
                    break;
                } else {
                    System.out.println("Incorrect...you have "+attempt+" tries remaning");
                }
            } 
        
            if (userName.equals("Olivia")){
                System.out.println("Enter The Password:_____________");
                pass=input1.nextLine();
                attempt-=1;
                if (pass.equals("Malden21")){
                    System.out.println("Access Granted! Welcome to The Database");
                    attempt=3;
                    break;
                } else {
                    System.out.println("Incorrect...you have "+attempt+" tries remaning");
                }
            } 
        
            if (userName.equals("Campbell")){
                System.out.println("Enter The Password:_____________");
                pass=input1.nextLine();
                attempt-=1;
                if (pass.equals("NSHS2025")){
                    System.out.println("Access Granted! Welcome to The Database");
                    attempt=3;
                    break;
                } else {
                    System.out.println("Incorrect...you have "+attempt+" tries remaning");
                }
            
            } 
        } else {
            System.out.println("Account doesn't exist");
            System.exit(0);
        }
      
    } while (attempt!=0);
    //ran out of attempts statement 
    if (attempt==0){
        System.out.println("Account doesn't exist");
    } else {
    
    //start of database
    loadFile(database, "dataBase.txt");
    do {
        System.out.println("What would you like to do?");
        System.out.println("1. Add a song \n2. Remove song \n3. Change information of song \n4. See database\n5. Search category\n6. Exit");
        choice=input1.nextInt();
        if (choice == 1){
            add();
            writeArrayToFile(database, "dataBase.txt");
        }
        if (choice == 2){
            remove();
            writeArrayToFile(database, "dataBase.txt");
        }
        if (choice == 3){
            changeInfo();
            writeArrayToFile(database, "dataBase.txt");
        }
        if (choice == 4){
            printDatabase();
            writeArrayToFile(database, "dataBase.txt");
        }
        if (choice == 5){
            search();
            writeArrayToFile(database, "dataBase.txt");
        }
        if (choice==6){
            System.out.println(userName+" we hope to see you soon!");
            writeArrayToFile(database, "dataBase.txt");
        }
        
    } while (choice!=6);
}
}
}
