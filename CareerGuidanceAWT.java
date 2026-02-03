import java.awt.*;
import java.awt.event.*;

public class CareerGuidanceAWT extends Frame implements ActionListener {

    // Education level
    CheckboxGroup levelGroup;
    Checkbox after10, after12;

    // Interests
    Checkbox science, tech, commerce, arts, medical;

    Button submit, reset;
    TextArea result;

    CareerGuidanceAWT() {
        setTitle("Career Guidance System");
        setSize(700, 500);
        setLayout(new BorderLayout());

        // Title
        Label title = new Label("Career Guidance System", Label.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        
        Panel center = new Panel(new GridLayout(1, 2));

        // Left Panel (Inputs)
        Panel left = new Panel(new GridLayout(3, 1));

        // Education Panel
        Panel eduPanel = new Panel(new GridLayout(3, 1));
        eduPanel.add(new Label("Select Education Level"));

        levelGroup = new CheckboxGroup();
        after10 = new Checkbox("After 10th", levelGroup, false);
        after12 = new Checkbox("After 12th", levelGroup, false);

        eduPanel.add(after10);
        eduPanel.add(after12);

        // Interest Panel
        Panel interestPanel = new Panel(new GridLayout(6, 1));
        interestPanel.add(new Label("Select Interests"));

        science = new Checkbox("Science");
        tech = new Checkbox("Technology");
        commerce = new Checkbox("Commerce");
        arts = new Checkbox("Arts");
        medical = new Checkbox("Medical");

        interestPanel.add(science);
        interestPanel.add(tech);
        interestPanel.add(commerce);
        interestPanel.add(arts);
        interestPanel.add(medical);

        left.add(eduPanel);
        left.add(interestPanel);

        // Right Panel (Output)
        result = new TextArea();
        result.setEditable(false);

        center.add(left);
        center.add(result);

        add(center, BorderLayout.CENTER);

        /* ---------- BOTTOM PANEL ---------- */
        Panel bottom = new Panel();

        submit = new Button("Get Guidance");
        reset = new Button("Reset");

        bottom.add(submit);
        bottom.add(reset);

        add(bottom, BorderLayout.SOUTH);

        submit.addActionListener(this);
        reset.addActionListener(this);

        /* ---------- WINDOW CLOSE ---------- */
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    /* ---------- BUTTON LOGIC ---------- */
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == submit) {

            result.setText("");

            // Validation
            if (levelGroup.getSelectedCheckbox() == null) {
                result.setText("⚠ Please select education level (After 10th or After 12th).");
                return;
            }

            if (!science.getState() && !tech.getState() && !commerce.getState()
                    && !arts.getState() && !medical.getState()) {
                result.setText("⚠ Please select at least one interest.");
                return;
            }

            result.append("=== Career Guidance Report ===\n\n");

            /* ---------- AFTER 10TH ---------- */
            if (after10.getState()) {
                result.append("Education Level: After 10th\n\n");

                if (science.getState()) {
                    result.append("🔹 Science Stream\n");
                    result.append("Options: PCM / PCB\n");
                    result.append("Careers: Engineer, Doctor, Scientist\n\n");
                }

                if (commerce.getState()) {
                    result.append("🔹 Commerce Stream\n");
                    result.append("Careers: CA, CS, BBA, MBA\n\n");
                }

                if (arts.getState()) {
                    result.append("🔹 Arts Stream\n");
                    result.append("Careers: Designer, Lawyer, Writer\n\n");
                }
            }

            /* ---------- AFTER 12TH ---------- */
            if (after12.getState()) {
                result.append("Education Level: After 12th\n\n");

                if (tech.getState()) {
                    result.append("🔹 Technology Courses\n");
                    result.append("Courses: B.Tech, BCA, B.Sc IT\n");
                    result.append("Careers: Software Engineer, AI/ML Engineer\n\n");
                }

                if (medical.getState()) {
                    result.append("🔹 Medical Courses\n");
                    result.append("Courses: MBBS, BDS, Nursing\n");
                    result.append("Careers: Doctor, Healthcare Specialist\n\n");
                }

                if (commerce.getState()) {
                    result.append("🔹 Commerce Courses\n");
                    result.append("Courses: B.Com, BBA\n");
                    result.append("Careers: Accountant, Manager\n\n");
                }
            }
        }

        /* ---------- RESET ---------- */
        if (e.getSource() == reset) {
            levelGroup.setSelectedCheckbox(null);
            science.setState(false);
            tech.setState(false);
            commerce.setState(false);
            arts.setState(false);
            medical.setState(false);
            result.setText("");
        }
    }

    public static void main(String[] javapStrings) {
        new CareerGuidanceAWT();
    }
}
