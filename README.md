# TaskSet Domain-Specific Modeling Language (DSML)

## Project Overview

This project is a Domain-Specific Modeling Language (DSML) developed with Eclipse Modeling Framework (EMF) to simplify the modeling and code generation of communicating tasks for real-time systems. Using this DSML, developers can specify task sets at a high level of abstraction and automatically generate RT-POSIX compliant C code.

### Key Features
- Define periodic and sporadic tasks
- Define task ports (input/output) and data types
- Define communication connections between tasks
- Automatically generate complete RT-POSIX C code
- Model validation (uniqueness, positive constraints, port type matching, etc.)

---

## Import and Test Run

### 1. Environment Requirements

- Eclipse Modeling Tools 2022-06 or higher
- JDK 21 or higher
- Acceleo plugin (installed)
- CDT (C/C++ Development Tools) plugin

### 2. Prerequisites

**Important**: Projects are distributed across different Eclipse workspaces:

| Project | Location |
|---------|----------|
| `fr.se301b.taskset` | Development Eclipse Workspace |
| `fr.se301b.taskset.edit` | Development Eclipse Workspace |
| `fr.se301b.taskset.editor` | Development Eclipse Workspace |
| `fr.se301b.taskset.generator.c` | Development Eclipse Workspace |
| `fr.se301b.taskset.model.rtposixtp` | Development Eclipse Workspace |
| `fr.se301b.taskset.c.rtposixtp` | **Test Eclipse Workspace** |

### 3. Import Projects

#### 3.1 Import in Development Eclipse (Metamodel Projects)

Development Eclipse is the instance used for editing the metamodel.

1. Open Eclipse
2. `File` -> `Import` -> `General` -> `Existing Projects into Workspace`
3. Select the project directory and check the following projects(or import them separately):
   - `fr.se301b.taskset`
   - `fr.se301b.taskset.edit`
   - `fr.se301b.taskset.editor`

4. Click `Finish`

#### 3.2 Launch Test Eclipse

1. In Development Eclipse, right-click the `fr.se301b.taskset` project
2. Select `Run As` -> `Eclipse Application`
3. Wait for the new Eclipse window to start (this is Test Eclipse)

#### 3.3 Import in Test Eclipse (Generator, Model, and Runtime Projects)

In Test Eclipse:

1. `File` -> `Import` -> `General` -> `Existing Projects into Workspace`
2. Select the project directory and check the following projects(or import them separately):
   - `fr.se301b.taskset.generator.c`
   - `fr.se301b.taskset.model.rtposixtp`
   
   For `fr.se301b.taskset.c.rtposixtp`:
   - `File` -> `Import` -> `C/C++` -> `Existing code as Makefile Project`
3. Click `Finish`

> **Note**: Although `fr.se301b.taskset.generator.c` and `fr.se301b.taskset.model.rtposixtp` are imported in Test Eclipse, their source files remain in the Development Eclipse workspace. This is normal because both Eclipse instances share the same workspace directory.

### 4. Generate Code

In Test Eclipse:

1. Right-click the `fr.se301b.taskset.generator.c` project
2. Select `Run As` -> `Run Configurations...`
3. Select `Acceleo Application` -> `GenerateTasksCCode`
4. Configure parameters:
   - **Model**: Click `Browse...` and select `fr.se301b.taskset.model.rtposixtp/main.taskset`
   - **Target**: Click `Browse...` and select `fr.se301b.taskset.c.rtposixtp`
5. Click `Run`

After successful generation, the `main.c` file will be created in the `fr.se301b.taskset.c.rtposixtp` project.

### 5. Compile and Run

In Test Eclipse:

1. Switch to C/C++ perspective: `Window` -> `Perspective` -> `Open Perspective` -> `C/C++`
2. Right-click the `fr.se301b.taskset.c.rtposixtp` project
3. Select `Build Project`

In the terminal, navigate to the project directory and run:

```bash
cd fr.se301b.taskset.c.rtposixtp
make clean
make
sudo ./first_rt_posix_app
```

Note: sudo is required because the program uses the SCHED_FIFO scheduling policy.

### 6. Validate Model

In Test Eclipse:

1. Open fr.se301b.taskset.model.rtposixtp/main.taskset
2. Right-click the model file -> Validate
3. Check if any constraint violation errors appear


## Technology Stack
- **Metamodel**: EMF/Ecore
- **Code Generation**: Acceleo
- **Constraint Validation**: Java
- **Target Language**: C / RT-POSIX