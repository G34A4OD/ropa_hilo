package com.example.ropa_hilo;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button boton_borrar, btn_cabello, btn_polera, btn_pantalon, btn_zapato, btn_reloj;
    private ImageView img_steve, img_pelo, img_polera, img_pantalon, img_zapato, img_reloj;
    private ProgressBar barra1, barra2, barra3, barra4, barra5;
    private boolean estado_cabello = false;
    private boolean estado_polera = false;
    private boolean estado_pantalon = false;
    private boolean estado_zapato = false;
    private boolean estado_reloj = false;
    private Handler handler = new Handler(Looper.getMainLooper());
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializar vistas
        boton_borrar = findViewById(R.id.boton_borrar);
        btn_cabello = findViewById(R.id.btn_cabello);
        btn_polera = findViewById(R.id.btn_polera);
        btn_pantalon = findViewById(R.id.btn_pantalon);
        btn_zapato = findViewById(R.id.btn_zapato);
        btn_reloj = findViewById(R.id.btn_reloj);
        img_steve = findViewById(R.id.img_steve);
        img_pelo = findViewById(R.id.img_pelo);
        img_polera = findViewById(R.id.img_polera);
        img_pantalon = findViewById(R.id.img_pantalon);
        img_zapato = findViewById(R.id.img_zapato);
        img_reloj = findViewById(R.id.img_reloj);
        barra1 = findViewById(R.id.barra1);
        barra2 = findViewById(R.id.barra2);
        barra3 = findViewById(R.id.barra3);
        barra4 = findViewById(R.id.barra4);
        barra5 = findViewById(R.id.barra5);

        // Configurar botón de cabello
        btn_cabello.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(estado_cabello) return;
                estado_cabello = true;
                barra1.setVisibility(View.VISIBLE);
                btn_cabello.setVisibility(View.INVISIBLE);

                Thread thread1 = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        for (int i = 0; i <= 100; i++) {
                            final int progress = i;

                            try {
                                Thread.sleep(50);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }

                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    barra1.setProgress(progress);

                                    // Muestra la imagen del pelo cuando el progreso llega a 100
                                    if (progress == 100) {
                                        img_pelo.setVisibility(View.VISIBLE);
                                        barra1.setVisibility(View.INVISIBLE);
                                        btn_cabello.setVisibility(View.VISIBLE);
                                        estado_cabello = false;
                                    }
                                }
                            });
                        }
                    }
                });
                thread1.start();
            }
        });

        //botón de polera
        btn_polera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(estado_polera) return;
                estado_polera = true;
                barra2.setVisibility(View.VISIBLE);
                btn_polera.setVisibility(View.INVISIBLE);

                Thread thread2 = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        for (int i = 0; i <= 100; i++) {
                            final int progress = i;

                            try {
                                Thread.sleep(50);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }

                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    barra2.setProgress(progress);

                                    if (progress == 100) {
                                        img_polera.setVisibility(View.VISIBLE);
                                        barra2.setVisibility(View.INVISIBLE);
                                        btn_polera.setVisibility(View.VISIBLE);
                                        estado_polera = false;
                                    }
                                }
                            });
                        }
                    }
                });
                thread2.start();
            }
        });

        //botón de pantalón
        btn_pantalon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(estado_pantalon) return;
                estado_pantalon = true;
                barra3.setVisibility(View.VISIBLE);
                btn_pantalon.setVisibility(View.INVISIBLE);

                Thread thread3 = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        for (int i = 0; i <= 100; i++) {
                            final int progress = i;

                            try {
                                Thread.sleep(50);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }

                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    barra3.setProgress(progress);

                                    if (progress == 100) {
                                        img_pantalon.setVisibility(View.VISIBLE);
                                        barra3.setVisibility(View.INVISIBLE);
                                        btn_pantalon.setVisibility(View.VISIBLE);
                                        estado_pantalon = false;
                                    }
                                }
                            });
                        }
                    }
                });
                thread3.start();
            }
        });

        //botón de zapato
        btn_zapato.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(estado_zapato) return;
                estado_zapato = true;
                barra4.setVisibility(View.VISIBLE);
                btn_zapato.setVisibility(View.INVISIBLE);

                Thread thread4 = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        for (int i = 0; i <= 100; i++) {
                            final int progress = i;

                            try {
                                Thread.sleep(50);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }

                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    barra4.setProgress(progress);

                                    if (progress == 100) {
                                        img_zapato.setVisibility(View.VISIBLE);
                                        barra4.setVisibility(View.INVISIBLE);
                                        btn_zapato.setVisibility(View.VISIBLE);
                                        estado_zapato = false;
                                    }
                                }
                            });
                        }
                    }
                });
                thread4.start();
            }
        });

        // botón de reloj
        btn_reloj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(estado_reloj) return;
                estado_reloj = true;
                barra5.setVisibility(View.VISIBLE);
                btn_reloj.setVisibility(View.INVISIBLE);

                Thread thread5 = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        for (int i = 0; i <= 100; i++) {
                            final int progress = i;

                            try {
                                Thread.sleep(50);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }

                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    barra5.setProgress(progress);

                                    if (progress == 100) {
                                        img_reloj.setVisibility(View.VISIBLE);
                                        barra5.setVisibility(View.INVISIBLE);
                                        btn_reloj.setVisibility(View.VISIBLE);
                                        estado_reloj = false;
                                    }
                                }
                            });
                        }
                    }
                });
                thread5.start();
            }
        });

        // Botón de borrar
        boton_borrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Restablecer todas las imágenes a invisible
                img_pelo.setVisibility(View.INVISIBLE);
                img_polera.setVisibility(View.INVISIBLE);
                img_pantalon.setVisibility(View.INVISIBLE);
                img_zapato.setVisibility(View.INVISIBLE);
                img_reloj.setVisibility(View.INVISIBLE);
                // Restablecer todas las barras
                barra1.setVisibility(View.INVISIBLE);
                barra2.setVisibility(View.INVISIBLE);
                barra3.setVisibility(View.INVISIBLE);
                barra4.setVisibility(View.INVISIBLE);
                barra5.setVisibility(View.INVISIBLE);
                // Restablecer todos los botones para que se vean
                btn_cabello.setVisibility(View.VISIBLE);
                btn_polera.setVisibility(View.VISIBLE);
                btn_pantalon.setVisibility(View.VISIBLE);
                btn_zapato.setVisibility(View.VISIBLE);
                btn_reloj.setVisibility(View.VISIBLE);
                // Reiniciar los estados
                estado_cabello = false;
                estado_polera = false;
                estado_pantalon = false;
                estado_zapato = false;
                estado_reloj = false;
            }
        });

    }

}