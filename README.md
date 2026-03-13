# sistema experto de diagnóstico de maquinaria

proyecto desarrollado por **David Felipe García Ortiz** y **Santiago González Becerra**

---

## qué hace

le ingresás tres lecturas de sensores de una máquina y el sistema te dice qué está fallando y qué hacer al respecto.

los sensores son:
- temperatura en °C
- vibración en mm/s
- ruido en dB (también podés escribir `intermitente` en vibración y ruido)

---

## ejemplo

```
bienvenido al sistema de diagnóstico de maquinaria

id de la máquina: COMPRESOR-01
temperatura en °C: 130
vibración en mm/s (o escribí intermitente): 3.5
ruido en dB (o escribí intermitente): 80

máquina COMPRESOR-01 — 2026-03-13 10:15:30
temp 130.0°C  vibración alta  ruido alto
--------------------------------------------------
1) sobrecalentamiento crítico más falla mecánica  [EMERGENCIA]
   qué hacer: detener máquina inmediatamente
2) falla múltiple crítica  [EMERGENCIA]
   qué hacer: parada de emergencia y revisión completa
--------------------------------------------------

revisamos otra? (s/n):
```

---

## archivos

```
sistemasexperto/
├── Severidad.java       niveles de alerta
├── Regla.java           estructura de una regla
├── SistemaExperto.java  lógica de diagnóstico
└── Main.java            entrada del programa
```
