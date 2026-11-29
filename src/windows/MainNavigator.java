package windows;

public class MainNavigator {
    public MainNavigator() {
        showLogin();
    }

    public void showLogin() {
        new LoginWindow(this);
    }

    public void showGrades() {
        new GradesWindow();
    }

    public void setAction(String actionRoute) {
        // Comparar Strings con == es un problema porque == compara referencias
        // (si son el mismo objeto en memoria) y no el contenido del texto.
        // Dos Strings con el mismo texto pueden ser objetos distintos, y == daria false.
        // equals() compara el contenido, y poner el literal primero evita un NullPointerException.
        if ("login".equals(actionRoute)) {
            showLogin();
        } else if ("grades".equals(actionRoute)) {
            showGrades();
        }
    }
}