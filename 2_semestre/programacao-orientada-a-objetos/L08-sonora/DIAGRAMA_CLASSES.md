# Diagrama de Classes — Sonora (L08)

```text
                         Conteudo
              ┌─────────────────────────────┐
              │ - contador : int            │
              │ - id : int                  │
              │ - titulo : String            │
              │ - duracaoSegundos : int      │
              ├─────────────────────────────┤
              │ + Conteudo(...)              │
              │ + getId() : int              │
              │ # setId(int) : void          │
              │ + getTitulo() : String       │
              │ + setTitulo(String) : void   │
              │ + getDuracaoSegundos() : int │
              │ + setDuracaoSegundos(int)    │
              │ + reproduzir() : void        │
              │ + toString() : String        │
              └──────────────┬──────────────┘
                             │
                 ┌───────────┴───────────┐
                 │                       │
                 ▼                       ▼
          ┌───────────────┐       ┌────────────────┐
          │    Musica     │       │    Podcast     │
          ├───────────────┤       ├────────────────┤
          │ - artista     │       │ - apresentador │
          │ - album       │       │ - numeroEpisodio│
          ├───────────────┤       ├────────────────┤
          │ + getters/setters│    │ + getters/setters│
          │ + toString()  │       │ + toString()   │
          └───────────────┘       └────────────────┘

     Playlist ── contém ArrayList<Musica>
     Plataforma ── contém ArrayList<Musica> e ArrayList<Usuario>
```
