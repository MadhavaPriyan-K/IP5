import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/exam")
public class OnlineExamServlet extends HttpServlet {

    // Display the exam page
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Online Examination</title>");
        out.println("</head>");

        out.println("<body>");

        out.println("<h1>Online Examination System</h1>");
        out.println("<p>Exam page is available.</p>");

        // Link to the separate HTML file
        out.println("<a href='exam.html'>Start Exam</a>");

        out.println("</body>");
        out.println("</html>");
    }


    // Process exam answers
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        // Get answers
        String q1 = request.getParameter("q1");
        String q2 = request.getParameter("q2");
        String q3 = request.getParameter("q3");
        String q4 = request.getParameter("q4");

        int score = 0;

        // Question 1
        if ("HTML".equalsIgnoreCase(q1)) {
            score = score + 1;
        }
        else if (q1 != null) {
            score = score - 1;
        }


        // Question 2
        if ("doGet".equalsIgnoreCase(q2)) {
            score = score + 1;
        }
        else if (q2 != null) {
            score = score - 1;
        }


        // Question 3
        if ("Hyper Text Markup Language".equalsIgnoreCase(q3)) {
            score = score + 1;
        }
        else if (q3 != null && !q3.trim().isEmpty()) {
            score = score - 1;
        }


        // Question 4
        if ("Java".equalsIgnoreCase(q4)) {
            score = score + 1;
        }
        else if (q4 != null && !q4.trim().isEmpty()) {
            score = score - 1;
        }


        // Display result
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Exam Result</title>");
        out.println("</head>");

        out.println("<body>");

        out.println("<h1>Online Examination Result</h1>");

        out.println("<h3>Your Answers</h3>");

        out.println("<p>Question 1: " + q1 + "</p>");
        out.println("<p>Question 2: " + q2 + "</p>");
        out.println("<p>Question 3: " + q3 + "</p>");
        out.println("<p>Question 4: " + q4 + "</p>");

        out.println("<hr>");

        out.println("<h2>Total Score: " + score + " / 4</h2>");

        out.println("<p>Correct Answer = +1</p>");
        out.println("<p>Wrong Answer = -1</p>");
        out.println("<p>Unanswered = 0</p>");

        out.println("<br>");

        out.println("<a href='exam.html'>Take Exam Again</a>");

        out.println("</body>");
        out.println("</html>");
    }
}