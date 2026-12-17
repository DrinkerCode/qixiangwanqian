<template>
    <div id="snowScene"></div>
</template>
<style scoped>
#snowScene{
    width: 120rem;
    height: 67.5rem;
    position: absolute;
    top: 0;
    left: 0;
    /* background-color: rebeccapurple; */
}
</style>
<script setup lang="js">
import { ref,onMounted,onUnmounted,onBeforeUnmount} from 'vue';
import * as THREE from 'three';

let camera,  renderer, stats, parameters;
let mouseX = 0, mouseY = 0;
var scene = new THREE.Scene();
// scene.background = new THREE.Color( 0xffffff ); // 白色背景
let windowHalfX = window.innerWidth / 2;
let windowHalfY = window.innerHeight / 2;

const materials = [];
onMounted(async () => {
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

    camera = new THREE.PerspectiveCamera( 75, window.innerWidth / window.innerHeight, 1, 2000 );
    camera.position.z = 1000;

    // scene = new THREE.Scene();
    
    scene.fog = new THREE.FogExp2( 0x000000, 0.0004 );

    const geometry = new THREE.BufferGeometry();
    const vertices = [];

    const textureLoader = new THREE.TextureLoader();

    const assignSRGB = ( texture ) => {
        texture.colorSpace = THREE.SRGBColorSpace;
    };

    const sprite1 = textureLoader.load( '/src/assets/img/texture/sprites/snowflake1.png', assignSRGB );
    const sprite2 = textureLoader.load( '/src/assets/img/texture/sprites/snowflake2.png', assignSRGB );
    const sprite3 = textureLoader.load( '/src/assets/img/texture/sprites/snowflake3.png', assignSRGB );
    const sprite4 = textureLoader.load( '/src/assets/img/texture/sprites/snowflake4.png', assignSRGB );
    const sprite5 = textureLoader.load( '/src/assets/img/texture/sprites/snowflake5.png', assignSRGB );

    for ( let i = 0; i < 400; i ++ ) {

        const x = Math.random() * 2000 - 1000;
        const y = Math.random() * 2000 - 1000;
        const z = Math.random() * 2000 - 1000;
        vertices.push( x, y, z );

    }

    geometry.setAttribute( 'position', new THREE.Float32BufferAttribute( vertices, 3 ) );

    parameters = [
        [[ 1.0, 0.2, 0.5 ], sprite2, 30 ],
        [[ 0.95, 0.1, 0.5 ], sprite3, 25 ],
        [[ 0.90, 0.05, 0.5 ], sprite1, 30 ],
        [[ 0.85, 0, 0.5 ], sprite5, 28 ],
        [[ 0.80, 0, 0.5 ], sprite4, 25 ]
    ];

    for ( let i = 0; i < parameters.length; i ++ ) {

        const color = parameters[ i ][ 0 ];
        const sprite = parameters[ i ][ 1 ];
        const size = parameters[ i ][ 2 ];

        materials[ i ] = new THREE.PointsMaterial( { size: size, map: sprite, blending: THREE.AdditiveBlending, depthTest: false, transparent: true } );
        materials[ i ].color.setHSL( color[ 0 ], color[ 1 ], color[ 2 ], THREE.SRGBColorSpace );

        const particles = new THREE.Points( geometry, materials[ i ] );

        particles.rotation.x = Math.random() * 6;
        particles.rotation.y = Math.random() * 6;
        particles.rotation.z = Math.random() * 6;
        // scene.background = new THREE.Color( 0x000000 );
        scene.add( particles );

    }

    //

    renderer = new THREE.WebGLRenderer({ alpha: true });
    
  
    renderer.setPixelRatio(window.devicePixelRatio);
    renderer.setSize(window.innerWidth, window.innerHeight);

    // 将renderer的domElement插入到指定的div容器中
    const snowSceneElement = document.getElementById('snowScene');
  snowSceneElement.appendChild(renderer.domElement);
    document.body.style.touchAction = 'none';
    document.body.addEventListener( 'pointermove', onPointerMove );
    window.addEventListener( 'resize', onWindowResize );

}

function onWindowResize() {

    windowHalfX = window.innerWidth / 2;
    windowHalfY = window.innerHeight / 2;

    camera.aspect = window.innerWidth / window.innerHeight;
    camera.updateProjectionMatrix();

    renderer.setSize( window.innerWidth, window.innerHeight );

}

function onPointerMove( event ) {

    if ( event.isPrimary === false ) return;

    mouseX = event.clientX - windowHalfX;
    mouseY = event.clientY - windowHalfY;

}

//

function animate() {

    requestAnimationFrame( animate );

    render();
}

function render() {
  const currentTime = Date.now() * 0.00005;
  const rotationFactors = [1, 2, 3, 4, -5, -4, -3, -2, -1]; // 前4个为正，后5个为负

  camera.position.x += (mouseX - camera.position.x) * 0.01;
  camera.position.y += (-mouseY - camera.position.y) * 0.01;

  camera.lookAt(scene.position);

  for (let i = 0; i < scene.children.length; i++) {
    const object = scene.children[i];

    if (object instanceof THREE.Points) {
      object.rotation.y = currentTime * rotationFactors[i % 9];
    }
  }

  for (let i = 0; i < materials.length; i++) {
    materials[i].color.setHex(0xffffff); // 将所有粒子设置为白色（RGB模式下白色为#ffffff）
  }

  renderer.render(scene, camera);
}
</script>