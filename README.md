# Simulador de Terminal de Pagamentos (Mock POS)
como solicitado no documento:

https://docs.google.com/document/d/10pa-qtrhJwWh_3khWM0C_dLWY1j4RQXyw3tbB5ibPLI/edit?tab=t.0#heading=h.zgva7kwgi68n

### Arquitetura
- MAD - modern android development, arquitetura, bibliotecas e componentes modernos
- Kotlin - 2.2.10 como linguagem
- MVVM - segregação de responsabilidades, usar com compose junto do state gerenciamento de dados e estado e atualizacao automatica de ui
- UI Jetpack Compose - metodo moderno para criação de interface de usuário.  
- Asynchronous - Corotines para simular delay da transação
- Build Flavor - pode mudar cores e strings alterando build variants para o whitelabel
- Bibliotecas - foi importado androidx, material3, coroutines
- Testing - usado Junit


### Instruções
+ Para gerar versão whitelabel
    + View > Tool Windows > Build Variants
    + Na janela que abri > em Active Build Variant > selecionar um clientA ou clientB
    + em app/build.gradle em productFlavors tem a string de cada cliente
    + em src/clientA e src/clientB tem as cores de cada cliente no color.xml
    
+ separação de pastas MVVM
    + pasta /data - onde fica o model
    + pasta /viewmodel - onde fica o viewmodel
    + pasta /ui - onde fica o view, activity, screen e dialog ficou segregado
      +  em um futuro para requisições API pode criar a /repository e /service

+ Feito no Android Studio Narwhal Feature Drop
    + 2025.1.2 Patch

+ Suporte
    + se tiver algum comportamento de Android Studio não indo como planejado pode tentar ir em Android Studio > File > Invalidate Caches > Invalidate e restart
    + após selecionado o Build Variants se nao tiver gerando inicialmente a versão ir em Android Studio > Build > Compile All Sources 
    + qualquer outro tipo de suporte meu whatsapp: 61984413353 ou email: denys.araujo@gmail.com
    
