
package quizapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class QuizController {

    String[] questions = {
        "Which language is used for Android development?",
        "What is the brain of a computer?",
        "Which company developed Java?",
        "What does HTML stand for?",
        "Which data structure follows FIFO?"
    };

    String[][] options = {
        {"Python", "Java", "C", "HTML"},
        {"RAM", "CPU", "ROM", "Hard Disk"},
        {"Microsoft", "Google", "Sun Microsystems", "Apple"},
        {"Hyper Text Markup Language", "High Text Machine Language", "Hyper Tool Markup Language", "None"},
        {"Stack", "Queue", "Tree", "Graph"}
    };

    int[] answers = {1, 1, 2, 0, 1};

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/quiz")
    public String quiz(@RequestParam(defaultValue = "0") int q,
                       @RequestParam(defaultValue = "0") int score,
                       Model model) {

        if (q < 0 || q >= questions.length) {
            return "redirect:/";
        }

        model.addAttribute("question", questions[q]);
        model.addAttribute("options", options[q]);
        model.addAttribute("number", q + 1);
        model.addAttribute("total", questions.length);
        model.addAttribute("q", q);
        model.addAttribute("score", score);

        return "quiz";
    }

    @PostMapping("/submit")
    public String submit(@RequestParam int q,
                         @RequestParam int answer,
                         @RequestParam int score) {

        if (q < 0 || q >= questions.length || answer < 0 || answer >= 4) {
            return "redirect:/";
        }

        if (answer == answers[q]) {
            score++;
        }

        if (q == questions.length - 1) {
            return "redirect:/result?score=" + score;
        }

        return "redirect:/quiz?q=" + (q + 1) + "&score=" + score;
    }

    @GetMapping("/result")
    public String result(@RequestParam(defaultValue = "0") int score,
                         Model model) {
        model.addAttribute("score", score);
        model.addAttribute("total", questions.length);
        return "result";
    }
}

