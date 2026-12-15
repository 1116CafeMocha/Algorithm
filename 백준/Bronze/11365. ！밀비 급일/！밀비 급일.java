import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder sb = new StringBuilder();

        while(true){
            String input = br.readLine();
            if(input.equals("END")) break;
            sb.append(input);
            bw.write(sb.reverse().toString());
            bw.newLine();
            sb.setLength(0);
        }

        bw.flush();
    }

}
