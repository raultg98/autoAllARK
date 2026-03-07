package com;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;


public class BotController {
	
	private final static int DELAY = 120;
        private final static int DELAY_2 = 500;

	private AutoClicker bot;
	private Config config;
	
	public BotController(AutoClicker bot, Config config) {
		this.bot = bot;
		this.config = config;
	}
	
	/*
	 * 1. Abrir inventario
	 * 2. Subir los niveles
	 * 3. Cerrar inventario
	 */
	public void subirNiveles(int vida, int stam, int oxi, int food, int peso, int mele, boolean hayOxi) {
            Leveler leveler = new Leveler(bot, config);
            bot.tap(KeyEvent.VK_F); 
            bot.stableDelay(DELAY_2);
	
            if(hayOxi){
                leveler.subirNiveles(vida, stam, oxi, food, peso, mele);
            }else {
                leveler.subirNivelesSinOxi(vida, stam, food, peso, mele);
            }
            
	}
	
	/* 
	 * 1. Abrir inventario -> Hago el subirNivel antes asi no tengo que abrir
              dos veces el inventario
	 * 2. Moverse al buscador y hacer click
	 * 3. Escribir "saddle"+ nombreDino
	 * 4. Ir sobre el primer item del inventario
	 * 5. Pulsar la "E"
	 * 6. Cerrar el inventario
	 */
	public void ponerMontura(String nombreDino) {
                bot.stableDelay(DELAY_2);
                
		// 2. Moverse al buscador
		bot.move(config.getX("buscadorInventario"), config.getY("buscadorInventario"));
		System.out.println("PONRE MONTURA: IR AL BUSCADOR");
		bot.stableDelay(DELAY);
		bot.click();
		System.out.println("PONRE MONTURA: ACCEMOS CLICK EN EL BUSCADOR");
		bot.stableDelay(DELAY);
		
		// 3. Escribir
		setClipboard("saddle "+ nombreDino);
		bot.stableDelay(DELAY);
		bot.paste();
		bot.stableDelay(DELAY);
		
		// 4. Ir al primer item
		bot.move(config.getX("primerItem"), config.getY("primerItem"));
		bot.stableDelay(DELAY);
		bot.click();
		bot.stableDelay(DELAY);
		
		// 5. Pulsar "E"
		bot.tap(KeyEvent.VK_E);
		bot.stableDelay(DELAY_2);
		
		// 6. Cerrar Inventario
		bot.move(config.getX("cerrarInventario"), config.getY("cerrarInventario"));
		bot.stableDelay(DELAY);
		bot.click();
	}
	
	public void cambiarNombreCoordenadas(String nuevoNombre, int menu) {
		
	// 1. Mantener pulsada la tecla E
        bot.pressAndHold(KeyEvent.VK_E);
        bot.stableDelay(DELAY_2);
            
        System.out.println("MENU: "+ menu);

        // 2. Click en inventarioAjustes
        switch (menu) {
            case 7:
                bot.move(config.getX("inventarioAjustesMenu7"), config.getY("inventarioAjustesMenu7"));
                break;
            case 8:
                bot.move(config.getX("inventarioAjustesMenu8"), config.getY("inventarioAjustesMenu8"));
                break;
            case 10:
                System.out.println("DENTRO DEL MENU 10");
                bot.move(config.getX("inventarioAjustesMenu10"), config.getY("inventarioAjustesMenu10"));
                break;
            case 100:
                System.out.println("DENTRO DEL MENU 10 ESPECIAL");
                bot.move(config.getX("inventarioAjustesMenu10especial"), config.getY("inventarioAjustesMenu10especial"));
                break;
            default:
                 break;
        }
        
        bot.stableDelay(DELAY_2);
        bot.click();
        bot.stableDelay(DELAY);

        // 3. Click en cambiarNombreNoCastrado
        bot.move(config.getX("cambiarNombreNoCastrado"), config.getY("cambiarNombreNoCastrado"));
        bot.stableDelay(DELAY);
        bot.click();
        bot.stableDelay(DELAY);


        // 4. Soltar tecla E
        bot.release(KeyEvent.VK_E);
        bot.stableDelay(DELAY_2);

       // 5. Click en formulario de nombre
        bot.move(config.getX("cambiarNombreForm"), config.getY("cambiarNombreForm"));
        bot.stableDelay(DELAY);
        bot.click();              // primer click → activa ventana
        bot.stableDelay(DELAY);

        // 6. Escribir el nuevo nombre
        setClipboard(nuevoNombre);
        bot.stableDelay(DELAY);

        // Pegar con CTRL + V
        bot.paste();
        bot.stableDelay(DELAY);

        // 7. Aceptar el cambio de nombre
        bot.move(config.getX("aceptarCambioNombre"), config.getY("aceptarCambioNombre"));
        bot.stableDelay(DELAY);
        bot.click();

        System.out.println("Nombre cambiado a: " + nuevoNombre);
    }
	
	public void setClipboard(String text) {
	    StringSelection selection = new StringSelection(text);
	    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
	}
}
