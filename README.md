# KnowledgeWala Programming Exercises

A shared place for programming practice. Problems are posted in one folder, and each developer solves them in their own folder.

## Folder structure

| Folder | What goes in it |
| --- | --- |
| [`problems/`](problems/) | Problem statements, one file per problem |
| [`developer1/`](developer1/) | Developer 1's solutions |
| [`developer2/`](developer2/) | Developer 2's solutions |

## First-time setup (do this once)

1. Install [Git](https://git-scm.com/downloads) and [VS Code](https://code.visualstudio.com/).
2. In VS Code, open a terminal: **Terminal > New Terminal**.
3. Go to the folder where you keep your projects, then clone:

   ```
   git clone https://github.com/dharmsahu-hash/KnowledgeWala-Programming-Exercises.git
   ```

4. Open the project:

   ```
   cd KnowledgeWala-Programming-Exercises
   code .
   ```

5. Tell Git who you are (use your own name and email):

   ```
   git config user.name "Your Name"
   git config user.email "you@example.com"
   ```

To push your work you need write access. Ask the repository owner to add your GitHub account under **Settings > Collaborators**, then accept the invitation.

## Daily workflow

Run these in the VS Code terminal, from the project folder. Replace `developer1` with your own folder.

1. Get the latest problems and code before you start:

   ```
   git pull
   ```

2. Solve a problem inside your own folder.
3. Save your work to GitHub:

   ```
   git add developer1
   git commit -m "developer1: solve problem 001"
   git pull --rebase
   git push
   ```

## Rules

- Change files only in your own folder. This avoids merge conflicts.
- Name each solution after its problem, for example `developer1/001-sum-of-numbers/`.
- Never commit passwords, API keys or tokens.
