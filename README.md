# pagely
Contributors:
- Alexandra Dragan
- Alexandra Lache
- Daria Tanasie

Cluster commands:
- Create cluster:
    `kind create cluster --name pagely`

- Delete cluster:
    `kind delete cluster --name pagely`

- Test:
    `kubectl cluster-info --context kind-pagely`

Helm commands:
- Static validation:
    `helm lint helm/pagely --strict`

- No install render:
    `helm template pagely helm/pagely \
        --namespace pagely \
        > rendered.yaml`
    
- Inspect:
    `grep '^kind:' rendered.yaml`
    `grep 'image:' rendered.yaml`
    `grep 'replicas:' rendered.yaml`

- Install:
    `helm upgrade --install ticketing helm/ticketing \
        --namespace pagely \
        --create-namespace \
        --wait \
        --timeout 3m`

- Inspect:
    `helm list -n pagely`
    `helm status pagely -n pagely`
    `helm get values pagely -n pagely --all`