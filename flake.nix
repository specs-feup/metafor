{
  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";
    llvm-nix = {
      url = "github:Process-ing/llvm-nix";
      inputs = {
        llvm-project.url = "github:llvm/llvm-project/release/22.x";
        nixpkgs.follows = "nixpkgs";
      };
    };
  };

  outputs = { self, nixpkgs, llvm-nix }: let
    systems = [ "x86_64-linux" "aarch64-linux" ];
    forAllSystems = f: nixpkgs.lib.genAttrs systems f;
  in {
    devShells = forAllSystems (system: let
      pkgs = nixpkgs.legacyPackages.${system};
    in {
      default = pkgs.mkShell {
        nativeBuildInputs = with pkgs; [
          gradle
          jdk21
          jq
          llvm-nix.packages.${system}.default
          nodejs_22
          python3
        ];
      };
    });
  };
}