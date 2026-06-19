public class Main {

    public static void main(String[] args) {

        Thread serverThread = new Thread(() -> {
            Server.main(null);
        });

        serverThread.start();


        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        Thread clientThread = new Thread(() -> {
            Client.main(null);
        });

        clientThread.start();
    }
}