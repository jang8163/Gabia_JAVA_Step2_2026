package chapter09;

public class CA_HttpServeltMain_03 {

	public static void main(String[] args) {

		service(new CD_LoginService());
		service(new CB_FileDownloadService());
		
	}
	//method
	public static void service(CC_HttpServlet http) {
		http.service();
	}

}
