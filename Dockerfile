FROM codercom/code-server:latest
RUN mkdir -p /home/coder/project
ENV SHELL=/bin/bash
ENTRYPOINT ["sh","-c","exec code-server --bind-addr 0.0.0.0:${PORT:-10000} --auth password /home/coder/project"]
