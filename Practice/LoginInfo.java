package Practice;
class Login{
    public void loginSystem(String username , int password) {
        if("Ambuj".equals(username) && password == 2008) {
            System.out.println("Login Successfully...");
        }
        else{
            System.out.println("Enter Valid Username / Password...");
        }
    }
}
public class LoginInfo {
    public static void main(String[] args) {
        Login lg = new Login();
        lg.loginSystem("Ambuj", 2008);
    }
}
