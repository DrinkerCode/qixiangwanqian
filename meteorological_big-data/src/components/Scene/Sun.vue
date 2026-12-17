<template>
    <div id="container"></div>
</template>
<style scoped>
#container{
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0;
    left: 0;
    z-index: 0;
}
</style>
<script setup lang="js">
import * as THREE from 'three';
import { onMounted,ref,onBeforeUnmount } from 'vue';
import Stats from 'three/addons/libs/stats.module.js';

import { GUI } from 'three/addons/libs/lil-gui.module.min.js';
import { OrbitControls } from 'three/addons/controls/OrbitControls.js';
import { Water } from 'three/addons/objects/Water.js';
import { Sky } from 'three/addons/objects/Sky.js';

let container, stats;
let camera, scene, renderer;
let controls, water, sun, mesh;
let updateInterval;
const parameters = ref({
        elevation: 0,
        azimuth:160,
    });
onMounted(() => {
  init();
  animate();
});
onBeforeUnmount(() => {
	// 1. 清理场景
while (scene.children.length > 0) {
  const child = scene.children[0];

  if (child.isMesh || child.isLine || child.isPoints) {
    // 对于Mesh、Line、Points等，先清理其材质和几何体
    child.geometry.dispose();
    child.material.dispose();

    // 如果有自定义纹理，清理纹理
    if (child.material.map) child.material.map.dispose();
    // ... 其他纹理（normalMap、aoMap等）

  } else if (child.isLight) {
    // 对于灯光，不需要清理额外资源
  }

  // 移除场景中的子对象
  scene.remove(child);
}

// 2. 清理渲染器
renderer.dispose();

// 3. 如果使用了OrbitControls等控制器，取消事件监听
})

function init() {
    container = document.getElementById( 'container' );
    //
    renderer = new THREE.WebGLRenderer();
    renderer.setPixelRatio( window.devicePixelRatio );
    renderer.setSize( window.innerWidth, window.innerHeight );
    renderer.toneMapping = THREE.ACESFilmicToneMapping;
    renderer.toneMappingExposure = 0.5;
    if (container !== null) {
        container.appendChild( renderer.domElement );
    }
    //
    scene = new THREE.Scene();
    camera = new THREE.PerspectiveCamera( 55, window.innerWidth / window.innerHeight, 1, 20000 );
    camera.position.set( 30, 30, 100 );
    //
    sun = new THREE.Vector3();
    // Water
    const waterGeometry = new THREE.PlaneGeometry( 10000, 10000 );
    water = new Water(
        waterGeometry,
        {
            textureWidth: 512,
            textureHeight: 512,
            waterNormals: new THREE.TextureLoader().load( '/src/assets/img/texture/waternormals.jpg', function ( texture ) {

                texture.wrapS = texture.wrapT = THREE.RepeatWrapping;

            } ),
            sunDirection: new THREE.Vector3(),
            sunColor: 0xffffff,
            waterColor: 0x001e0f,
            distortionScale: 3.7,
            fog: scene.fog !== undefined
        }
    );
    water.rotation.x = - Math.PI / 2;
    scene.add( water );
    // Skybox
    const sky = new Sky();
    sky.scale.setScalar( 10000 );
    scene.add( sky );
    const skyUniforms = sky.material.uniforms;
    skyUniforms[ 'turbidity' ].value = 10;
    skyUniforms[ 'rayleigh' ].value = 2;
    skyUniforms[ 'mieCoefficient' ].value = 0.005;
    skyUniforms[ 'mieDirectionalG' ].value = 0.8;

    const pmremGenerator = new THREE.PMREMGenerator( renderer );
    const sceneEnv = new THREE.Scene();
    let renderTarget;
    function updateSun() {
    const phi = THREE.MathUtils.degToRad(90 - parameters.value.elevation);
  const theta = THREE.MathUtils.degToRad(parameters.value.azimuth);
        sun.setFromSphericalCoords( 1, phi, theta );
        sky.material.uniforms[ 'sunPosition' ].value.copy( sun );
        water.material.uniforms[ 'sunDirection' ].value.copy( sun ).normalize();
        if ( renderTarget !== undefined ) renderTarget.dispose();
        sceneEnv.add( sky );
        renderTarget = pmremGenerator.fromScene( sceneEnv );
        scene.add( sky );
        scene.environment = renderTarget.texture;
    }
    updateSun();

    //

    const geometry = new THREE.BoxGeometry( 30, 30, 30 );
    const material = new THREE.MeshStandardMaterial( { roughness: 0 } );

    mesh = new THREE.Mesh( geometry, material );
    // scene.add( mesh );

    updateInterval = setInterval(() => {
    parameters.value.elevation += 0.1;
    parameters.value.azimuth += 0.2;

    // 检查并重置参数范围
    if (parameters.value.elevation > 90) {
      parameters.value.elevation = 0;
    }
    if (parameters.value.azimuth > 360) {
      parameters.value.azimuth = 0
    }

    updateSun();
  }, 1000);

    controls = new OrbitControls( camera, renderer.domElement );
    controls.maxPolarAngle = Math.PI * 0.495;
    controls.target.set( 0, 10, 0 );
    controls.minDistance = 40.0;
    controls.maxDistance = 200.0;
    controls.update();



    window.addEventListener( 'resize', onWindowResize );

}

function onWindowResize() {

    camera.aspect = window.innerWidth / window.innerHeight;
    camera.updateProjectionMatrix();

    renderer.setSize( window.innerWidth, window.innerHeight );

}

function animate() {

    requestAnimationFrame( animate );
    render();
    // stats.update();

}

function render() {
    const time = performance.now() * 0.001;
    water.material.uniforms[ 'time' ].value += 1.0 / 60.0;
    renderer.render( scene, camera );

}
</script>