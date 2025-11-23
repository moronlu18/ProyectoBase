# 📚 Estructura del Proyecto Android (Arquitectura Hexagonal + Compose + MVVM)

Este proyecto está organizado mediante una arquitectura **Hexagonal / Clean Architecture**, dividiendo el sistema en **módulos independientes**, cada uno con responsabilidades claras.

A continuación se explica qué contiene cada módulo y qué papel cumple en la aplicación.

---

## 🏛️ 1. `app/` — Capa de Aplicación

Este módulo representa el punto de entrada de la app y su configuración global.

### Contiene
- `MainActivity.kt`
- Navegación raíz (Compose Navigation)
- Configuración de:
    - Hilt (DI)
    - Temas globales
    - Recursos generales
- `Application.kt`
- Integración final de todos los módulos del sistema

### Función
- Orquestar dominio + infraestructura + datos + UI
- Ensamblar todos los módulos funcionales
- No implementa lógica de negocio

---

## 🎨 2. `base/ui/` — Componentes UI Reutilizables

Módulo con elementos visuales comunes y reutilizables en toda la app.

### Contiene
- Componentes Compose reutilizables (`BaseButton`, `BaseDialog`, etc.)
- Modelos de estado (`UiState`)
- Navegación abstracta (`Navigator`)
- Temas globales (`Theme.kt`, colores, tipografías)

### Función
- Evitar duplicación de código de UI
- Mantener consistencia visual en toda la app
- Ofrecer infraestructuras visuales comunes

---

## 🧠 3. `domain/ddd/` — Dominio Puro (Reglas de Negocio)

Es el núcleo lógico de la aplicación.  
Totalmente independiente de Android, Room, Compose, Retrofit o cualquier framework.

### Contiene
- **Entidades** (`Account`, `Person`, `Film`)
- **Value Objects**
- **Servicios de dominio**
- **Eventos de dominio**
- **Casos de uso (UseCases)**
- **Interfaces de repositorio** (contratos)

### Función
- Expresar reglas de negocio
- Garantizar la integridad del sistema
- Mantener independencia tecnológica

---

## 🧭 4. `domain/navigation/` — Navegación Abstracta

Módulo que define la navegación sin depender de Android.

### Contiene
- `AppDestination` (destinos tipados)
- Interfaces de navegación y rutas abstractas

### Función
- Permitir que ViewModels emitan destinos sin depender de Compose Navigation
- Mantener el dominio aislado de frameworks

---

## 🏗️ 5. Módulos de Infraestructura

Módulos dedicados a implementaciones técnicas externas al dominio.

---

### 5.1. `infrastructure.database/` — Persistencia (Room)

### Contiene
- Entidades Room (`@Entity`)
- DAOs (`PersonDao`, `FilmDao`, etc.)
- `AppDatabase`
- Mappers entre dominio ↔ Room
- Módulos Hilt para proveer DAOs y base de datos

### Función
- Gestionar almacenamiento local
- Servir como infraestructura para los repositorios de datos

---

### 5.2. `infrastructure.printer/`

### Contiene
- Adaptadores de impresión
- Generación de documentos
- Controladores de hardware relacionados

### Función
- Ofrecer capacidades de impresión u operaciones de I/O especializadas

---

### 5.3. `infrastructure.firebase/`

### Contiene
- Firebase Analytics
- Crashlytics
- Remote Config
- Cloud Messaging

### Función
- Integración con servicios de Firebase

---

## 🧩 6. Módulos de Datos por Funcionalidad

Cada módulo `data.<feature>` implementa la lógica de acceso a datos de una funcionalidad concreta
del proyecto Star Wars (conexión a SWAPI, mapeo de datos, y repositorios).

El alumnado debe implementar los siguientes módulos:

- `data.accountsignup/`
- `data.accountsignin/`
- `data.accountsettings/`

- `data.filmcreation/`
- `data.filmlist/`
- `data.filmdetail/`

- `data.personcreation/`
- `data.personlist/`
- `data.persondetail/`

- `data.planetcreation/`
- `data.planetlist/`
- `data.planetdetail/`

- `data.speciescreation/`
- `data.specieslist/`
- `data.speciesdetail/`

Cada uno de estos módulos deberá encargarse de:
- Definir sus DTOs remotos.
- Implementar sus repositorios del dominio.
- Crear sus mappers entre dominio ↔ datos.
- Consumir SWAPI o la base de datos local según sea necesario.

