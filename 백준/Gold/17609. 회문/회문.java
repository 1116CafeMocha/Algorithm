import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader((System.in)));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int T = Integer.parseInt(br.readLine());
        while(T-- > 0) {
            String input = br.readLine();
            bw.write(check(input)+"\n");
        }

        bw.flush();
    }

    // 회문, 유사회문, 일반 문자열 확인 (0, 1, 2)
    public static int check(String str){
        int left = 0;
        int right = str.length()-1;

        while(left < right){
            char l = str.charAt(left);
            char r = str.charAt(right);

            if(l == r) {
                left++;
                right--;
            } else {
                if(isPalindrome(str, left+1, right) || isPalindrome(str, left, right-1))
                    return 1;
                return 2;
            }
        }

        return 0;
    }

    // 회문 확인
    public static boolean isPalindrome(String str, int left, int right){

        while(left < right){
            char l = str.charAt(left);
            char r = str.charAt(right);
            
            // 한 번이라도 다르면 회문x
            if(l != r) return false;

            left++;
            right--;
        }

        return true;
    }

}
