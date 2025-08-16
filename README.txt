Student Manager (VS Code + MySQL)

1) Run the DB script
   - Open MySQL terminal:
       mysql -u root
   - Then run the script:
       SOURCE /full/path/to/studentdb.sql;
   - Check:
       USE studentdb; SELECT * FROM students;

2) Add MySQL connector jar
   - Download mysql-connector-j-<version>.zip (Platform Independent)
   - Extract and put the .jar into the lib/ folder
   - VS Code auto-includes lib/**/*.jar via .vscode/settings.json

3) Compile & Run (Windows)
   - Compile:
       javac -cp ".;lib/*" -d out src\Main.java src\db\DB.java src\model\Student.java src\dao\StudentDAO.java src\ui\StudentForm.java
   - Run:
       java -cp ".;out;lib/*" Main

4) Compile & Run (macOS/Linux)
   - Compile:
       javac -cp ".:lib/*" -d out src/Main.java src/db/DB.java src/model/Student.java src/dao/StudentDAO.java src/ui/StudentForm.java
   - Run:
       java -cp ".:out:lib/*" Main

Notes
- DB user: root, password: (blank)
- Images are in images/. You can replace them anytime.
