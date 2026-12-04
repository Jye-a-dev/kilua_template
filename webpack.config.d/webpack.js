config.resolve.modules.push("kotlin");
if (config.devServer) {
  config.devServer.client = {
    overlay: false,
  };
  config.devServer.hot = true;
  config.devServer.open = false;
  config.devServer.host = "0.0.0.0";
  config.devServer.port = process.env.PORT ? Number(process.env.PORT) : 5000;
  config.devServer.historyApiFallback = true;
  config.devtool = "eval-cheap-source-map";
} else {
  config.devtool = undefined;
}

config.performance = {
  assetFilter: function (assetFilename) {
    return !assetFilename.endsWith(".js");
  },
};
