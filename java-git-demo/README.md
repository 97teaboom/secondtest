# Java Git Demo

一个用于练习 Git 的小型 Java 待办清单项目。项目不大，但包含 Maven 标准目录、单元测试、可执行 jar、`.gitignore` 和中文 README。

## 功能

- 添加、查看、完成、删除、清空任务
- 任务编号自动递增，标题自动去除首尾空格
- 支持交互模式和单条命令模式
- 数据保存在内存中，每次启动都是一个新的清单
- 使用 JUnit 5 编写单元测试

## 环境要求

- JDK 8 或更高版本
- Maven 3.6 或更高版本

## 目录结构

```text
java-git-demo/
├── .gitignore
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/com/example/gitdemo/
    │       ├── App.java
    │       ├── Task.java
    │       ├── TaskNotFoundException.java
    │       └── TaskService.java
    └── test/
        └── java/com/example/gitdemo/
            ├── TaskServiceTest.java
            └── TaskTest.java
```

## 快速开始

在项目根目录执行：

```bash
# 运行单元测试
mvn clean test

# 打包，生成 target/java-git-demo.jar
mvn package

# 启动交互模式
java -jar target/java-git-demo.jar
```

交互模式示例：

```text
> add 学习 Git
已添加: [ ] #1 学习 Git
> add 写单元测试
已添加: [ ] #2 写单元测试
> list
[ ] #1 学习 Git
[ ] #2 写单元测试
> done 1
已完成: [x] #1 学习 Git
> remove 2
已删除: [ ] #2 写单元测试
> exit
```

也可以直接带参数执行单条命令：

```bash
java -jar target/java-git-demo.jar add "学习 Git"
java -jar target/java-git-demo.jar list
```

## Git 练习建议

本项目尚未初始化 Git，可以自己从头练习：

```bash
git init
git add .
git status
git commit -m "chore: initial project"
git branch -M main

# 新建分支练习
git switch -c feature/greeting
# 修改文件后提交
git add .
git commit -m "feat: add greeting"
git switch main
git merge feature/greeting

# 查看历史
git log --oneline --graph --all
```

可以尝试的练习：

1. 修改 `README.md`，用 `git diff` 查看改动。
2. 新建分支修改 `TaskService`，再合并回 `main`。
3. 在两个分支修改同一行，故意制造并解决一次冲突。
4. 用 `git stash` 暂存未提交的修改，切换分支后再恢复。
5. 运行 `mvn clean`，观察 `target/` 被 `.gitignore` 忽略，不会出现在 `git status` 中。
