FROM ubuntu:latest
LABEL authors="loki6"

ENTRYPOINT ["top", "-b"]