import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PlaylistLinkedList playlist = new PlaylistLinkedList();

        while (true) {

            System.out.println("\n1. Add Song");
            System.out.println("2. Remove Song");
            System.out.println("3. Show Playlist");
            System.out.println("4. Search Song");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Title: ");
                    String t = sc.nextLine();
                    System.out.print("Artist: ");
                    String a = sc.nextLine();
                    System.out.print("Duration: ");
                    int d = sc.nextInt();
                    playlist.addSong(t, a, d);
                    break;

                case 2:
                    System.out.print("Remove Title: ");
                    playlist.removeSong(sc.nextLine());
                    break;

                case 3:
                    playlist.display();
                    break;

                case 4:
                    System.out.print("Search with Title or Singer: ");
                    playlist.search(sc.nextLine());

                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}
