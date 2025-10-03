# YABC — Yet Another Battle City

## Datos de la Universidad
- **Universidad:** Universidad de Buenos Aires
- **Facultad:** Facultad de Ingeniería
- **Materia:** Paradigmas de Programación

## Docentes
- **Profesor:** Diego Essaya 

- **Jefe de Trabajos Prácticos:** Santiago Maraggi

- **Corrector:** Dante Finci

- **Ayudantes**: 
  - Alberto Carmona 
  - Dante Finci 
  - José Ignacio Castro Martínez 
  - Lihuén Carranza 
  - Luca Salluzzi 
  - María Macarena Vita Sanchez

- **Colaboradores**:
  - Ezequiel Urbina
  - Federico Nicolás Pagnotta Lemes
  - Franco Ricciardo Calderaro
  - Lautaro Trabado
  - Leonel Rolon
  - Leticia Figueroa
  - Martín Fernandez Lahore
  - Matías Rea 
  - Yaco Santamarina

## Integrantes
- Mariana Lilen Pizzi
- Macarena Amigo 

## Nombre del grupo
- Artilleras

## Nombre del Proyecto
- TP1: YABC - Yet Another Battle City

## Descripción breve del proyecto
El juego reproduce la dinámica del Battle City: defender la base mientras se destruyen todos los tanques enemigos de cada nivel, en total son 3. Soporta 1 o 2 jugadores en simultáneo, enemigos con IA de estados simple, power-ups (Granada, Casco, Estrella) y sonidos. El diseño separa Modelo (lógica del juego), Controlador y Vista (JavaFX: render, sonido, teclado). El proyecto está implementado en Java y trata de cumplir con los principios de programación orientado a objetos.

## Instrucciones para ejecución
Requisitos:
- JDK 21 (o versión compatible)
- Maven

Comandos:
- mvn javafx:run -> Ejecutar el juego (recomendado)
- mvn test -> Ejecutar tests (opcional)

## Instrucciones de juego
#### Jugador 1

- Mover: W (↑), A (←), S (↓), D (→)

- Disparar: Espacio (SPACE)

#### Jugador 2

- Mover: Flechas (↑ ↓ ← →)

- Disparar: Enter