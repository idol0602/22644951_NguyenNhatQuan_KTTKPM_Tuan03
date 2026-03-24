# 🚀 Quick Start Guide

## 1️⃣ Compile Everything

### Option A: Use the batch script
```bash
compile.bat
```

### Option B: Manual compile
```bash
mkdir target\classes
javac -d target/classes -sourcepath src/main/java ^
  src/main/java/NguyenNhatQuan/observer/*.java ^
  src/main/java/NguyenNhatQuan/Main.java ^
  src/main/java/NguyenNhatQuan/stock/*.java ^
  src/main/java/NguyenNhatQuan/task/*.java ^
  src/main/java/Adapter/*.java ^
  src/main/java/QuanLyThuVien/*.java ^
  src/main/java/QuanLyThuVien/observer/*.java ^
  src/main/java/QuanLyThuVien/search/*.java ^
  src/main/java/QuanLyThuVien/borrow/*.java
```

## 2️⃣ Run Demos

### Observer Pattern Demo
```bash
run_observer_demo.bat
```
or
```bash
java -cp target/classes NguyenNhatQuan.Main
```

### Adapter Pattern Demo
```bash
run_adapter_demo.bat
```
or
```bash
java -cp target/classes Adapter.AdapterDemo
```

### Library Management System Demo (All 5 Patterns)
```bash
run_library_demo.bat
```
or
```bash
java -cp target/classes QuanLyThuVien.MainLibrary
```

## 3️⃣ View Diagrams

### View PlantUML diagrams online:
1. Go to https://www.plantuml.com/plantuml/
2. Paste content from `docs/*.puml` files

### Or render locally (if PlantUML installed):
```bash
plantuml docs\library_system.puml
plantuml docs\stock_observer.puml
plantuml docs\task_observer.puml
plantuml docs\adapter.puml
```

## 4️⃣ Read Documentation

- **README.md** - Complete guide with all pattern explanations
- **LIBRARY_SYSTEM_SUMMARY.md** - Library system specific details
- **COMPLETION_REPORT.md** - Project completion summary

## 5️⃣ Project Structure Overview

```
Project Root
├── src/main/java/
│   ├── NguyenNhatQuan/          # Observer Pattern
│   ├── Adapter/                 # Adapter Pattern
│   └── QuanLyThuVien/           # Library System (5 Patterns)
├── docs/
│   ├── library_system.puml
│   ├── stock_observer.puml
│   ├── task_observer.puml
│   └── adapter.puml
├── target/classes/              # Compiled .class files
├── README.md
├── LIBRARY_SYSTEM_SUMMARY.md
├── COMPLETION_REPORT.md
├── QUICK_START.md               # This file
├── compile.bat
├── run_observer_demo.bat
├── run_adapter_demo.bat
└── run_library_demo.bat
```

## ✅ Verification Checklist

After running the demos, verify:

- [ ] Observer demo shows Stock/Investor and Task/TeamMember notifications
- [ ] Adapter demo shows JSON↔XML conversions
- [ ] Library demo shows:
  - Books being added
  - Observer notifications
  - Search results by different strategies
  - Borrow with decorators
  - Book returning

## 🎯 Pattern Summary

| Pattern | Demo Location | Key Concept |
|---------|---------------|-------------|
| **Singleton** | QuanLyThuVien.Library | Single instance of Library |
| **Factory Method** | QuanLyThuVien.BookFactory | Create different book types |
| **Strategy** | QuanLyThuVien.search | Switch search algorithms |
| **Observer** | NguyenNhatQuan.Main & QuanLyThuVien | Event notifications |
| **Decorator** | QuanLyThuVien.borrow | Compose borrow features |

## 🆘 Troubleshooting

### Issue: "Cannot find symbol"
**Solution:** Make sure to compile ALL source files in order (observer first, then main classes)

### Issue: "javac not found"
**Solution:** Add Java JDK to PATH environment variable

### Issue: "Classes not found at runtime"
**Solution:** Ensure target/classes directory exists and contains compiled .class files

### Issue: PlantUML diagrams not rendering
**Solution:** Use online viewer at https://www.plantuml.com/plantuml/

## 📚 Further Learning

1. **Study the Source Code**
   - Start with `src/main/java/QuanLyThuVien/Library.java` (Singleton)
   - Then `BookFactory.java` (Factory Method)
   - Then `search/SearchStrategy.java` (Strategy)
   - Then `LibraryUser.java` (Observer)
   - Finally `borrow/` directory (Decorator)

2. **Read Design Pattern Books**
   - "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
   - "Head First Design Patterns" by Freeman & Freeman

3. **Experiment**
   - Modify the code to add new book types
   - Add new search strategies
   - Create new decorators for borrow features
   - Implement new observers

---

**Status:** ✅ Ready to run
**Last Updated:** March 24, 2026

Good luck! 🎉

