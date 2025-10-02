# Python support in IntelliJ IDEA (for LangChain4j contributors)

Audience: contributors who prefer working with Python inside IntelliJ IDEA alongside this Java/Kotlin multi-module project.

Note: The LangChain4j repository currently does not contain Python source files. These instructions are provided to help you set up IntelliJ IDEA for Python scripts you may add locally (e.g., utilities, experiments) or for future Python modules, without checking in IDE-specific files.

## Prerequisites
- IntelliJ IDEA (Community or Ultimate)
- JetBrains “Python” plugin installed (File > Settings > Plugins > Marketplace > search for "Python")
- Python 3.10+ installed on your system (Windows recommended path via `py` or from python.org)

## Configure a Python SDK / Virtual Environment (Windows)
1. Open the LangChain4j project in IntelliJ IDEA.
2. Ensure the Python plugin is enabled (File > Settings > Plugins).
3. Create a virtual environment for your scripts:
   - Open Terminal in IntelliJ (PowerShell on Windows) at the project root:
     - `py -m venv .venv` (or `python -m venv .venv`)
   - Activate it:
     - PowerShell: `.\.venv\Scripts\Activate.ps1`
4. In IntelliJ, configure the Python interpreter:
   - File > Settings > Project: <project name> > Python Interpreter
   - Click the gear icon > Add > Existing Environment
   - Select `.venv\Scripts\python.exe`

We recommend adding `.venv/` to your global gitignore if you create it locally; do not commit the environment.

## Creating and running a Python script
- Right-click any directory (e.g., a local folder you create under `scripts/`), New > Python File.
- Write your script. IntelliJ will use the configured interpreter for highlighting and execution.
- Run via gutter icon or create a Run/Debug configuration:
  - Run > Edit Configurations > + > Python
  - Script path: <path to your script>
  - Python interpreter: select the `.venv` interpreter

Note: We do not commit IDE-specific files (.idea). Run configurations are local and should not be committed unless your team decides to share them via `.run/` patterns.

## Testing with pytest (optional)
1. Install pytest into your virtual environment:
   - `pip install -U pip pytest`
2. Create tests under a folder such as `tests/` and name them `test_*.py`.
3. In IntelliJ:
   - Run > Edit Configurations > + > Python tests > pytest
   - Working directory: project root (or the tests folder)
   - Interpreter: select the `.venv` interpreter

## Formatting and linting (optional)
If you use Python locally, we suggest:
- Black for formatting: `pip install black`
- Flake8 for linting: `pip install flake8`
- mypy for type checking: `pip install mypy`

In IntelliJ:
- File > Settings > Tools > File Watchers
  - Add Black to format on save (optional)
- File > Settings > Tools > External Tools or Quality Tools (depending on plugin support) to wire Flake8/mypy

These tools are optional; do not commit their configs unless a Python module is officially added to the repo with agreed tooling.

## Coexistence with Maven (Java/Kotlin build)
- The project builds via Maven (Java 17 baseline). Python setup is independent.
- Keep Python artifacts out of the Java build unless a dedicated module is introduced.
- If you add Python-only utilities, place them under a separate local folder (e.g., `scripts/`) and avoid committing virtual environments or IDE files.

## Troubleshooting (Windows)
- If activation scripts are blocked, run PowerShell as Administrator and set:
  - `Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser`
- Ensure IntelliJ is using the correct interpreter (check the status bar Python SDK selector or Project Settings).

## Policy
- Do not commit `.idea/` or `.venv/`.
- Discuss any plan to add Python modules to the main repository with maintainers first (see CONTRIBUTING.md priorities and guidelines).
