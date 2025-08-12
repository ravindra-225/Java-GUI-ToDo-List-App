# Java-GUI-ToDo-List-App  
## 📌 Overview  
- The Java GUI To-Do App is a simple desktop-based task management application built using Java Swing.  
- It allows users to add, edit, and delete tasks from a list, and saves tasks to a file so they remain available even after closing the app.  

## 🛠 Tools & Technologies Used  
- Java 8+ – Core programming language  
- Java Swing – For GUI components (JFrame, JList, JTextField, JButton, etc.)  
- File I/O (BufferedReader, BufferedWriter) – For saving and loading tasks  
- Spring Tool Suite – For coding and running the project  
- Git & GitHub – For version control and hosting the code  

## 🚀 Features  
✅ Add Tasks – Enter a task in the text field and add it to the list  
✅ Edit Tasks – Modify any selected task    
✅ Delete Tasks – Remove selected tasks from the list  
✅ Persistent Storage – Tasks are saved to ToDo-list.txt  
✅ Placeholder Text – "Write the task here..." disappears when typing    
✅ Auto-load Previous Tasks – Automatically loads tasks from file at startup  

## 📂 Project Structure

ToDoApp/  
│  
├── src/com/example/todolist/ToDoApp.java    # Main application code  
├── ToDo-list.txt                            # Stores saved tasks  
├── README.md                                # Project documentation  
├── screenshots/                             # Folder for screenshots  
└── .gitignore                               # Ignored files for Git  
## ⚙️ How to Run   
1️⃣ Clone the repository  
  git clone https://github.com/<your-username>/ToDoApp.git  
  cd ToDoApp  

2️⃣ Compile and run using terminal  
  javac -d . src/com/example/todolist/ToDoApp.java  
  java com.example.todolist.ToDoApp  

3️⃣ Or run from Eclipse/STS  
- Open the project in Eclipse or Spring Tool Suite  
- Right-click ToDoApp.java → Run As → Java Application

## 🖥 Usage Instructions  
- Type a task in the field "Write the task here..."
- Click Add Task to save it to the list
- Select a task and click Edit Task to modify it
- Select a task and click Delete Task to remove it
- Close the app — all tasks are saved automatically

## 📸 Screenshots  
🔹 Main UI – Add Task  

<img width="478" height="485" alt="Screenshot 2025-08-12 124521" src="https://github.com/user-attachments/assets/36dbff24-0d5d-485f-b35a-0b3bdb6a011b" />  
<img width="481" height="491" alt="Screenshot 2025-08-12 124650" src="https://github.com/user-attachments/assets/00391ea3-1729-45d1-83b6-43adc0687919" />  

🔹 Editing a Task  

<img width="510" height="491" alt="Screenshot 2025-08-12 124713" src="https://github.com/user-attachments/assets/7ec6435e-5a5d-49c4-854b-972554fd8c7a" />  
<img width="489" height="495" alt="Screenshot 2025-08-12 124736" src="https://github.com/user-attachments/assets/84a2f4e5-1afa-4bab-9a04-396871070228" />

🔹 Deleting a Task  

<img width="490" height="500" alt="Screenshot 2025-08-12 124816" src="https://github.com/user-attachments/assets/2a235b1c-36f7-4a92-814e-e112da6efb3e" />

<img width="508" height="505" alt="Screenshot 2025-08-12 124752" src="https://github.com/user-attachments/assets/ca905a3c-cbe1-47f9-9081-e1e077e66b8e" />

<img width="488" height="499" alt="Screenshot 2025-08-12 124802" src="https://github.com/user-attachments/assets/b9282c88-4566-4a4e-a0fd-d55c1f83cacb" />

🔹 Tasks Saved in File  

<img width="484" height="490" alt="Screenshot 2025-08-12 124602" src="https://github.com/user-attachments/assets/2e5642b0-615a-49f5-8d23-c7492465ec67" />
<img width="481" height="491" alt="Screenshot 2025-08-12 124650" src="https://github.com/user-attachments/assets/53d03809-29c8-41cf-b281-75c8b02b9902" />
<img width="488" height="499" alt="Screenshot 2025-08-12 124802" src="https://github.com/user-attachments/assets/657fcb88-32b8-4190-9084-410614be9881" />

## 📄 Notes
- The tasks are stored in ToDo-list.txt in the project directory
- The file is created automatically if it doesn’t exist
- Editing and deleting require selecting a task first
