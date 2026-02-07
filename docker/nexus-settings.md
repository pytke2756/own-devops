Ha beléptél adminként akkor: 
    settings-> repository -> Repositories -> Create -> 
        1. maven2 (hosted) -> név. nexus-snapshot/nexus-release (ehhez megfelelő version policy)
        2. maven2 (group) -> név: nexus-group ->
                                    lent hozzá adod: maven-central, nexus-snapshot/release
        3. helm (hosted) -> név: helm-private->
                    helm repo add my-nexus http://<NEXUS_URL>/repository/helm-private --username <felhasznalonev> --password <jelszo>

                    helm repo list

                    helm package <chart-neve>

                    curl -u <felhasznalo>:<jelszo> http://<NEXUS_URL>/repository/helm-private/ --upload-file my-chart-0.1.0.tgz

                    ----
                    vagy
                    Telepítés: helm plugin install https://github.com/chartmuseum/helm-push
                    Feltöltés: helm cm-push my-chart-0.1.0.tgz my-nexus
                    ----