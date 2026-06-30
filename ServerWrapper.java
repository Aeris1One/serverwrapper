public class ServerWrapper {
    public static void main(String[] args) {
        try {
            ProcessBuilder pb = new ProcessBuilder("./start.sh");

            pb.inheritIO();
            Process p = pb.start();
            p.waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
