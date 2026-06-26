#!/bin/bash

DEPLOY_DIR="/usr/local/takeout"

echo "=========================================="
echo "  Takeout 项目部署脚本"
echo "=========================================="

if [ ! -d "$DEPLOY_DIR" ]; then
    echo "创建部署目录: $DEPLOY_DIR"
    mkdir -p $DEPLOY_DIR
fi

cd $DEPLOY_DIR

echo ""
echo "1. 拉取最新代码..."
if [ -d ".git" ]; then
    git pull
else
    echo "请先克隆项目到 $DEPLOY_DIR"
    exit 1
fi

echo ""
echo "2. 停止现有容器..."
docker-compose down 2>/dev/null

echo ""
echo "3. 清理旧镜像..."
docker-compose rm -f 2>/dev/null

echo ""
echo "4. 构建并启动服务..."
docker-compose up -d --build

echo ""
echo "5. 等待服务启动..."
sleep 10

echo ""
echo "6. 检查服务状态..."
docker-compose ps

echo ""
echo "=========================================="
echo "  部署完成!"
echo "=========================================="
echo ""
echo "访问地址: http://服务器IP"
echo "后端API: http://服务器IP:9001"
echo ""
echo "常用命令:"
echo "  查看日志: docker-compose logs -f"
echo "  查看app日志: docker-compose logs -f app"
echo "  重启服务: docker-compose restart"
echo "  停止服务: docker-compose down"
echo ""
