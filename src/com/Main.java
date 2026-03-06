package com;

import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;
import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import com.github.kwhat.jnativehook.keyboard.NativeKeyListener;
import java.awt.AWTException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.sikuli.script.FindFailed;

public class Main {
    
    private final static int DELAY = 200;

    private static Dinosaurio dinoActivo;
    private static int[] nivelesActivos;
    private static String nombreActivo;
    private static boolean montura;
    
    private static volatile boolean ejecutando = false;

    public static void main(String[] args) throws AWTException, InterruptedException, FindFailed {
        try{
            AutoClicker bot = new AutoClicker();
            
            InputStream is = Main.class
                .getClassLoader()
                .getResourceAsStream("resources/configuracion/coordenadas.json");
            
            System.out.println(is);

            if (is == null) {
                throw new RuntimeException("No se encontro coordenadas.json");
            }

            Config config = new Config(is);
            
            BotController botController = new BotController(bot, config);

            Inicio inicio = new Inicio();

            inicio.setInicioListener((dino, niveles, nombre) -> {
                dinoActivo = dino;
                nombreActivo = nombre;
                nivelesActivos = niveles.clone();
                
                System.out.println("CONFIG RECIBIDA EN MAIN: " + dino.getNombre());
            });

            inicio.setVisible(true);
            
            Logger logger = Logger.getLogger(GlobalScreen.class.getPackage().getName());
            logger.setLevel(Level.OFF);
            logger.setUseParentHandlers(false);


            GlobalScreen.registerNativeHook();
            GlobalScreen.addNativeKeyListener(new NativeKeyListener(){
                
                @Override
                public void nativeKeyPressed(NativeKeyEvent e) {
                    if(e.getKeyCode() != NativeKeyEvent.VC_F6){
                        return;
                    }
                    
                    if(dinoActivo == null || nivelesActivos == null){
                        System.out.println("No hay configuracion activa");
                        return;
                    }
                    
                    ejecutarBot(botController);
                }
                
            });
        } catch (NativeHookException e) {
            e.printStackTrace();
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private static void ejecutarBot(BotController botController){
        
        if(ejecutando){
            System.out.println("El bot ya esta ejecutandose");
            return;
        }
        
        ejecutando = true;
        
        new Thread(() -> {
            try {
                System.out.println("Iniciando bot para: " + nombreActivo + 
                                    " con los niveles: " + Arrays.toString(nivelesActivos));
                
                botController.subirNiveles(
                        nivelesActivos[0],
                        nivelesActivos[1],
                        nivelesActivos[2],
                        nivelesActivos[3],
                        nivelesActivos[4],
                        nivelesActivos[5],
                        dinoActivo.getOxi()
                );

                Thread.sleep(200);
                
                if(dinoActivo.hasSaddle()){
                    botController.ponerMontura(dinoActivo.getNombre());
                }
                
                Thread.sleep(300);
                
                botController.cambiarNombreCoordenadas(nombreActivo, dinoActivo.getMenu());
             
                System.out.println("Bot finalizado");
            } catch (Exception e) {
                e.printStackTrace();
            }finally {
                ejecutando = false;
            }
        }).start();
    }
}