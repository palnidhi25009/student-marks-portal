package JDBSCODE;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.sql.*;

@WebServlet("/studentresult")
public class portalservlet extends HttpServlet {

    private void printHeader(PrintWriter out, String title) {
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>" + title + "</title>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<link href='https://fonts.googleapis.com/css2?family=Sora:wght@300;400;600;700&family=JetBrains+Mono:wght@400;600&display=swap' rel='stylesheet'>");
        out.println("<style>");
        out.println("*{box-sizing:border-box;margin:0;padding:0}");
        out.println("body{font-family:'Sora',sans-serif;background:#0f0c29;background:linear-gradient(135deg,#0f0c29,#302b63,#24243e);min-height:100vh;color:#e2e8f0;padding:30px 20px}");
        out.println(".card{background:rgba(255,255,255,0.06);backdrop-filter:blur(20px);border:1px solid rgba(255,255,255,0.1);border-radius:20px;padding:30px;margin:20px auto;max-width:900px;box-shadow:0 25px 50px rgba(0,0,0,0.4)}");
        out.println("h1{font-size:2em;font-weight:700;color:#a78bfa;margin-bottom:5px}");
        out.println("h2{font-size:1.4em;color:#c4b5fd;margin-bottom:20px}");
        out.println("h3{font-size:1.1em;color:#a78bfa;margin-bottom:12px}");
        out.println(".badge{display:inline-block;background:rgba(167,139,250,0.2);color:#a78bfa;border:1px solid #a78bfa;border-radius:50px;padding:4px 14px;font-size:0.8em;font-weight:600;margin-bottom:20px}");
        out.println("table{width:100%;border-collapse:collapse;margin-top:10px}");
        out.println("th{background:rgba(167,139,250,0.2);color:#a78bfa;padding:12px 16px;text-align:left;font-size:0.9em;letter-spacing:1px;text-transform:uppercase}");
        out.println("td{padding:12px 16px;border-bottom:1px solid rgba(255,255,255,0.07);color:#e2e8f0;font-family:'JetBrains Mono',monospace;font-size:0.9em}");
        out.println("tr:hover td{background:rgba(167,139,250,0.08)}");
        out.println(".student-group{background:rgba(255,255,255,0.04);border:1px solid rgba(167,139,250,0.2);border-radius:14px;margin-bottom:20px;overflow:hidden}");
        out.println(".student-header{background:rgba(167,139,250,0.15);padding:14px 20px;display:flex;align-items:center;gap:12px}");
        out.println(".student-avatar{width:40px;height:40px;border-radius:50%;background:linear-gradient(135deg,#a78bfa,#7c3aed);display:flex;align-items:center;justify-content:center;font-weight:700;font-size:1.1em;color:white}");
        out.println(".student-name{font-size:1.05em;font-weight:600;color:#c4b5fd}");
        out.println(".student-id{font-family:'JetBrains Mono',monospace;font-size:0.8em;color:#9ca3af}");
        out.println(".subject-row{display:flex;align-items:center;justify-content:space-between;padding:12px 20px;border-bottom:1px solid rgba(255,255,255,0.05)}");
        out.println(".subject-name{color:#e2e8f0;font-size:0.95em}");
        out.println(".marks-pill{background:linear-gradient(135deg,#a78bfa,#7c3aed);color:white;padding:4px 14px;border-radius:50px;font-family:'JetBrains Mono',monospace;font-weight:600;font-size:0.9em}");
        out.println(".marks-high{background:linear-gradient(135deg,#34d399,#059669)}");
        out.println(".marks-mid{background:linear-gradient(135deg,#fbbf24,#d97706)}");
        out.println(".marks-low{background:linear-gradient(135deg,#f87171,#dc2626)}");
        out.println(".msg-success{background:rgba(52,211,153,0.15);border:1px solid #34d399;color:#34d399;padding:16px 20px;border-radius:12px;font-weight:600}");
        out.println(".msg-error{background:rgba(248,113,113,0.15);border:1px solid #f87171;color:#f87171;padding:16px 20px;border-radius:12px;font-weight:600}");
        out.println(".dashboard-grid{display:grid;grid-template-columns:1fr 1fr;gap:20px;margin-top:20px}");
        out.println("@media(max-width:600px){.dashboard-grid{grid-template-columns:1fr}}");
        out.println(".panel{background:rgba(255,255,255,0.05);border:1px solid rgba(255,255,255,0.1);border-radius:14px;padding:22px}");
        out.println("input,select{width:100%;padding:13px 16px;background:rgba(255,255,255,0.07);border:1px solid rgba(255,255,255,0.15);border-radius:10px;color:#e2e8f0;font-family:'Sora',sans-serif;font-size:0.95em;margin-top:6px;transition:all 0.3s}");
        out.println("input:focus,select:focus{outline:none;border-color:#a78bfa;background:rgba(167,139,250,0.1);box-shadow:0 0 0 3px rgba(167,139,250,0.15)}");
        out.println("select option{background:#302b63;color:#e2e8f0}");
        out.println("label{font-size:0.85em;color:#9ca3af;font-weight:600;letter-spacing:0.5px;text-transform:uppercase}");
        out.println(".form-group{margin-bottom:16px}");
        out.println("button,.btn{display:inline-block;padding:13px 24px;background:linear-gradient(135deg,#a78bfa,#7c3aed);color:white;border:none;border-radius:10px;font-family:'Sora',sans-serif;font-weight:700;font-size:0.95em;cursor:pointer;width:100%;margin-top:8px;transition:all 0.3s;letter-spacing:0.5px}");
        out.println("button:hover{transform:translateY(-2px);box-shadow:0 10px 30px rgba(124,58,237,0.4)}");
        out.println(".teacher-greeting{display:flex;align-items:center;gap:15px;background:rgba(167,139,250,0.12);border:1px solid rgba(167,139,250,0.3);border-radius:14px;padding:18px 22px;margin-bottom:24px}");
        out.println(".teacher-avatar{width:50px;height:50px;border-radius:50%;background:linear-gradient(135deg,#a78bfa,#7c3aed);display:flex;align-items:center;justify-content:center;font-size:1.4em}");
        out.println(".greeting-text{font-size:0.9em;color:#9ca3af}");
        out.println(".greeting-name{font-size:1.2em;font-weight:700;color:#c4b5fd}");
        out.println("</style></head><body>");
    }

    private void printFooter(PrintWriter out) {
        out.println("</body></html>");
    }

    private String getMarksClass(int marks) {
        if (marks >= 75) return "marks-pill marks-high";
        if (marks >= 50) return "marks-pill marks-mid";
        return "marks-pill marks-low";
    }

    private String getInitials(String name) {
        if (name == null || name.trim().isEmpty()) return "?";
        String[] parts = name.trim().split("\\s+");
        if (parts.length == 1) return String.valueOf(parts[0].charAt(0)).toUpperCase();
        return (String.valueOf(parts[0].charAt(0)) + String.valueOf(parts[parts.length - 1].charAt(0))).toUpperCase();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // AJAX endpoint: fetch student name by ID
        if ("fetchStudentName".equals(action)) {
            response.setContentType("text/plain;charset=UTF-8");
            String studentId = request.getParameter("studentId");
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Nidhi", "root", "7715831801");
                PreparedStatement ps = con.prepareStatement("SELECT studentName FROM results WHERE studentId=? LIMIT 1");
                ps.setString(1, studentId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    out.print(rs.getString("studentName"));
                } else {
                    out.print("");
                }
                con.close();
            } catch (Exception e) {
                out.print("");
            }
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Nidhi", "root", "7715831801");

            // Teacher Login
            if ("login".equals(action)) {
                String teacherId = request.getParameter("teacherId");
                String password = request.getParameter("password");

                PreparedStatement ps = con.prepareStatement("SELECT * FROM teachers WHERE teacherId=? AND password=?");
                ps.setString(1, teacherId);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String teacherName = rs.getString("teacherName");
                    printHeader(out, "Teacher Dashboard");
                    out.println("<div class='card'>");
                    out.println("<div class='teacher-greeting'>");
                    out.println("<div class='teacher-avatar'>👨‍🏫</div>");
                    out.println("<div><div class='greeting-text'>Welcome back,</div>");
                    out.println("<div class='greeting-name'>" + teacherName + "</div></div>");
                    out.println("</div>");
                    out.println("<h1>🎓 Teacher Dashboard</h1>");
                    out.println("<p style='color:#9ca3af;margin-bottom:24px'>Manage student results below</p>");

                    out.println("<div class='dashboard-grid'>");

                    // Add/Update Result Form with subject dropdown
                    out.println("<div class='panel'>");
                    out.println("<h3>📝 Add / Update Result</h3>");
                    out.println("<form action='studentresult' method='post'>");
                    out.println("<input type='hidden' name='action' value='addResult'>");
                    out.println("<div class='form-group'>");
                    out.println("<label>Student ID</label>");
                    out.println("<input type='text' name='studentId' id='teacherStudentId' required placeholder='e.g. STU001' oninput='lookupStudentName(this.value)'>");
                    out.println("</div>");
                    out.println("<div class='form-group'>");
                    out.println("<label>Student Name</label>");
                    out.println("<input type='text' name='studentName' id='autoStudentName' placeholder='Auto-filled from database' readonly style='opacity:0.7;cursor:default'>");
                    out.println("</div>");
                    out.println("<div class='form-group'>");
                    out.println("<label>Subject</label>");
                    out.println("<select name='subject' required>");
                    out.println("<option value='' disabled selected>— Select Subject —</option>");

                    // Load subjects from DB
                    PreparedStatement subPs = con.prepareStatement("SELECT subjectName FROM subjects ORDER BY subjectName");
                    ResultSet subRs = subPs.executeQuery();
                    while (subRs.next()) {
                        String sub = subRs.getString("subjectName");
                        out.println("<option value='" + sub + "'>" + sub + "</option>");
                    }

                    out.println("</select>");
                    out.println("</div>");
                    out.println("<div class='form-group'>");
                    out.println("<label>Marks (out of 100)</label>");
                    out.println("<input type='number' name='marks' required placeholder='0 – 100' min='0' max='100'>");
                    out.println("</div>");
                    out.println("<button type='submit'>💾 Save Result</button>");
                    out.println("</form></div>");

                    // View All Results
                    out.println("<div class='panel'>");
                    out.println("<h3>📊 View All Results</h3>");
                    out.println("<p style='color:#9ca3af;font-size:0.9em;margin-bottom:20px'>See every student's marks grouped by student.</p>");
                    out.println("<form action='studentresult' method='post'>");
                    out.println("<input type='hidden' name='action' value='fetchAll'>");
                    out.println("<button type='submit'>🔍 Fetch All Results</button>");
                    out.println("</form></div>");

                    out.println("</div>"); // dashboard-grid

                    // JS for auto-fetching student name
                    out.println("<script>");
                    out.println("let nameTimer;");
                    out.println("function lookupStudentName(id) {");
                    out.println("  clearTimeout(nameTimer);");
                    out.println("  if (id.length < 2) { document.getElementById('autoStudentName').value=''; return; }");
                    out.println("  nameTimer = setTimeout(() => {");
                    out.println("    fetch('studentresult?action=fetchStudentName&studentId=' + encodeURIComponent(id))");
                    out.println("      .then(r => r.text()).then(name => {");
                    out.println("        document.getElementById('autoStudentName').value = name || '';");
                    out.println("        document.getElementById('autoStudentName').placeholder = name ? 'Found: ' + name : 'New student – enter name';");
                    out.println("        if (!name) { document.getElementById('autoStudentName').removeAttribute('readonly'); document.getElementById('autoStudentName').style.opacity='1'; document.getElementById('autoStudentName').style.cursor='text'; }");
                    out.println("        else { document.getElementById('autoStudentName').setAttribute('readonly',''); document.getElementById('autoStudentName').style.opacity='0.7'; document.getElementById('autoStudentName').style.cursor='default'; }");
                    out.println("      });");
                    out.println("  }, 400);");
                    out.println("}");
                    out.println("</script>");

                    out.println("</div>"); // card
                    printFooter(out);
                } else {
                    printHeader(out, "Login Failed");
                    out.println("<div class='card'>");
                    out.println("<div class='msg-error'>❌ Invalid Teacher ID or Password. Please try again.</div>");
                    out.println("<a href='javascript:history.back()' style='display:inline-block;margin-top:16px;color:#a78bfa'>← Go Back</a>");
                    out.println("</div>");
                    printFooter(out);
                }
            }

            // Add or Update Result
            else if ("addResult".equals(action)) {
                String studentId = request.getParameter("studentId");
                String studentName = request.getParameter("studentName");
                String subject = request.getParameter("subject");
                int marks = Integer.parseInt(request.getParameter("marks"));

                PreparedStatement check = con.prepareStatement("SELECT * FROM results WHERE studentId=? AND subject=?");
                check.setString(1, studentId);
                check.setString(2, subject);
                ResultSet rs = check.executeQuery();

                printHeader(out, "Result Saved");
                out.println("<div class='card'>");
                if (rs.next()) {
                    PreparedStatement ps = con.prepareStatement(
                            "UPDATE results SET marks=?, studentName=? WHERE studentId=? AND subject=?");
                    ps.setInt(1, marks);
                    ps.setString(2, studentName);
                    ps.setString(3, studentId);
                    ps.setString(4, subject);
                    ps.executeUpdate();
                    out.println("<div class='msg-success'>✅ Marks updated for <strong>" + studentName + "</strong> → " + subject + " : " + marks + "</div>");
                } else {
                    PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO results(studentId, studentName, subject, marks) VALUES (?,?,?,?)");
                    ps.setString(1, studentId);
                    ps.setString(2, studentName);
                    ps.setString(3, subject);
                    ps.setInt(4, marks);
                    ps.executeUpdate();
                    out.println("<div class='msg-success'>✅ Result added for <strong>" + studentName + "</strong> → " + subject + " : " + marks + "</div>");
                }
                out.println("<a href='javascript:history.back()' style='display:inline-block;margin-top:16px;color:#a78bfa'>← Back to Dashboard</a>");
                out.println("</div>");
                printFooter(out);
            }

            // Fetch One Student's Results (student view — grouped, visual cards)
            else if ("fetchOne".equals(action)) {
                String studentId = request.getParameter("studentId");
                PreparedStatement ps = con.prepareStatement("SELECT * FROM results WHERE studentId=? ORDER BY subject");
                ps.setString(1, studentId);
                ResultSet rs = ps.executeQuery();

                printHeader(out, "My Results");
                out.println("<div class='card'>");

                boolean found = false;
                String studentName = "";
                int totalMarks = 0, subjectCount = 0;
                StringBuilder subjectRows = new StringBuilder();

                while (rs.next()) {
                    found = true;
                    studentName = rs.getString("studentName");
                    int marks = rs.getInt("marks");
                    String subject = rs.getString("subject");
                    totalMarks += marks;
                    subjectCount++;
                    String pillClass = getMarksClass(marks);
                    subjectRows.append("<div class='subject-row'>");
                    subjectRows.append("<div class='subject-name'>📘 " + subject + "</div>");
                    subjectRows.append("<div class='" + pillClass + "'>" + marks + " / 100</div>");
                    subjectRows.append("</div>");
                }

                if (found) {
                    double avg = (double) totalMarks / subjectCount;
                    String avgClass = getMarksClass((int) avg);
                    out.println("<div class='student-group'>");
                    out.println("<div class='student-header'>");
                    out.println("<div class='student-avatar'>" + getInitials(studentName) + "</div>");
                    out.println("<div><div class='student-name'>" + studentName + "</div>");
                    out.println("<div class='student-id'>ID: " + studentId + "</div></div>");
                    out.println("<div style='margin-left:auto;text-align:right'>");
                    out.println("<div style='font-size:0.8em;color:#9ca3af'>Average</div>");
                    out.println("<div class='" + avgClass + "'>" + String.format("%.1f", avg) + "</div>");
                    out.println("</div>");
                    out.println("</div>");
                    out.println(subjectRows.toString());
                    out.println("</div>");
                } else {
                    out.println("<div class='msg-error'>❌ No results found for Student ID: <strong>" + studentId + "</strong></div>");
                }
                out.println("<a href='javascript:history.back()' style='display:inline-block;margin-top:16px;color:#a78bfa'>← Go Back</a>");
                out.println("</div>");
                printFooter(out);
            }

            // Fetch All Results — grouped by student, no repeated names
            else if ("fetchAll".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM results ORDER BY studentId, subject");
                ResultSet rs = ps.executeQuery();

                printHeader(out, "All Results");
                out.println("<div class='card'>");
                out.println("<h1>📊 All Student Results</h1>");
                out.println("<p style='color:#9ca3af;margin-bottom:24px'>Grouped by student, no duplicates</p>");

                String lastId = null;
                boolean hasData = false;
                boolean groupOpen = false;

                while (rs.next()) {
                    hasData = true;
                    String sid = rs.getString("studentId");
                    String sname = rs.getString("studentName");
                    String subject = rs.getString("subject");
                    int marks = rs.getInt("marks");

                    if (!sid.equals(lastId)) {
                        if (groupOpen) out.println("</div>"); // close prev group
                        out.println("<div class='student-group'>");
                        out.println("<div class='student-header'>");
                        out.println("<div class='student-avatar'>" + getInitials(sname) + "</div>");
                        out.println("<div><div class='student-name'>" + sname + "</div>");
                        out.println("<div class='student-id'>ID: " + sid + "</div></div>");
                        out.println("</div>");
                        groupOpen = true;
                        lastId = sid;
                    }
                    String pillClass = getMarksClass(marks);
                    out.println("<div class='subject-row'>");
                    out.println("<div class='subject-name'>📘 " + subject + "</div>");
                    out.println("<div class='" + pillClass + "'>" + marks + " / 100</div>");
                    out.println("</div>");
                }

                if (groupOpen) out.println("</div>"); // close last group
                if (!hasData) out.println("<div class='msg-error'>No results found in the database.</div>");

                out.println("<a href='javascript:history.back()' style='display:inline-block;margin-top:20px;color:#a78bfa'>← Back to Dashboard</a>");
                out.println("</div>");
                printFooter(out);
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<div style='color:red;padding:20px'>Error: " + e.getMessage() + "</div>");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}