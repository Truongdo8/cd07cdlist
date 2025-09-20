package murach.album;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {

        HttpSession session = request.getSession();
        String album = request.getParameter("album");

        if (album != null) {
            session.setAttribute("album", album);
        }

        // Nếu chưa login thì chuyển tới trang login
        if (session.getAttribute("user") == null) {
            RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
            dispatcher.forward(request, response);
        } else {
            // Nếu đã login thì đi thẳng tới download
            response.sendRedirect("download.jsp");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {

        String email = request.getParameter("email");
        String firstname = request.getParameter("firstname");

        HttpSession session = request.getSession();
        session.setAttribute("user", firstname);

        // Giữ lại album đã chọn từ session
        String album = (String) session.getAttribute("album");
        if (album == null) {
            album = "j97"; // mặc định nếu chưa chọn
            session.setAttribute("album", album);
        }

        // Cookies
        Cookie nameCookie = new Cookie("firstNameCookie", firstname);
        Cookie emailCookie = new Cookie("emailCookie", email);
        nameCookie.setMaxAge(60*60*24*365);
        emailCookie.setMaxAge(60*60*24*365);
        response.addCookie(nameCookie);
        response.addCookie(emailCookie);

        response.sendRedirect("download.jsp");
    }
}
