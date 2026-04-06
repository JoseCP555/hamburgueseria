# 🍔 Sistema de Pedidos - Hamburguesería

Sistema orientado a objetos en Java para gestionar pedidos de hamburguesas, basado en diagrama de flujo.

## 📁 Estructura del proyecto

```
hamburguesa/
├── Hamburguesa.java     # Clase principal con atributos, getters, setters y precio
├── SistemaPedidos.java  # CRUD completo de la lista de pedidos
├── Main.java            # Flujo interactivo completo (diagrama de flujo)
└── README.md
```

## 🚀 Cómo ejecutar

### Desde terminal
```bash
javac *.java
java Main
```

### Desde Visual Studio Code
1. Instala la extensión **Extension Pack for Java**
2. Abre la carpeta `hamburguesa/`
3. Abre `Main.java` y presiona **▶ Run**

## 🍔 Tipos de hamburguesa

| Tipo         | Precio base |
|--------------|-------------|
| Clásica      | $8.000      |
| Doble Carne  | $12.000     |
| Pollo        | $10.000     |
| BBQ          | $11.000     |
| Vegetariana  | $9.000      |

**Extras:** Queso +$1.500 | Tocineta +$2.000  
**Tamaños:** Pequeño (base) | Mediano +$2.000 | Grande +$4.000

## ⚙️ Funcionalidades (CRUD)

- ✅ **Agregar** pedido nuevo
- 📋 **Ver** todos los pedidos
- ✏️ **Editar** un pedido por índice
- 🗑️ **Eliminar** un pedido por índice
- 🔍 **Buscar** pedidos por nombre de cliente
- 🧹 **Limpiar** toda la lista

## 📤 Subir a GitHub

```bash
git init
git add .
git commit -m "Sistema de pedidos hamburguesas - Java OOP"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/TU_REPO.git
git push -u origin main
```
