public class PlaylistLinkedList {
    Node head;

    // Add Song
    public void addSong(String title, String singer, int duration)
    {
        Node newNode = new Node(title, singer, duration);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Remove Song
    public void removeSong(String title)
    {

        if (head == null)
        {
            System.out.println("Playlist is empty");
            return;
        }

        if (head.title.equalsIgnoreCase(title))
        {
            System.out.println("Removed: " + head.title);
            head = head.next;
            return;
        }
        Node curr = head;
        while (curr.next != null && !curr.next.title.equalsIgnoreCase(title))
        {
            curr = curr.next;
        }

        if (curr.next == null)
        {
            System.out.println("Song not found");
        } else
        {
            System.out.println("Removed: " + curr.next.title);
            curr.next = curr.next.next;
        }
    }

    // Display Playlist
    public void display() {
        if (head == null) {
            System.out.println("Playlist empty");
            return;
        }

        Node temp = head;
        int i = 1;

        System.out.println("\n--- Playlist ---");
        while (temp != null) {
            System.out.println(i++ + ". " + temp.title + " - " + temp.singer + " (" + temp.duration + "s)");
            temp = temp.next;
        }
    }

    // Search Song
    public boolean search(String titleOrSinger) {

        Node temp = head;

        while (temp != null) {

            if (temp.title.equalsIgnoreCase(titleOrSinger) || temp.singer.equalsIgnoreCase(titleOrSinger)) {
                System.out.println("Found: " + temp.title + " | " + temp.singer);
                return true;
            }

            temp = temp.next;  // now this line is reachable
        }

        System.out.println("Song not found");
        return false;
    }

}
